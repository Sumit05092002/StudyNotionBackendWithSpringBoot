package com.example.StudyNotionBackend.Service;

import com.example.StudyNotionBackend.DTOS.PaymentRequest;
import com.example.StudyNotionBackend.Exception.CourseNotFoundException;
import com.example.StudyNotionBackend.Exception.PaymentInvalidException;
import com.example.StudyNotionBackend.Exception.UserNotFoundException;
import com.example.StudyNotionBackend.Models.Course;
import com.example.StudyNotionBackend.Models.CustomUserDetails;
import com.example.StudyNotionBackend.Models.Users;
import com.example.StudyNotionBackend.Repository.AuthRepo;
import com.example.StudyNotionBackend.Repository.CourseRepo;
import com.razorpay.Order;
import com.razorpay.Payment;
import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;
import org.apache.commons.codec.binary.Hex;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.util.Base64;

@Service
public class PaymentService {

    @Value("${razorpay.keyId}")
    private String keyId;
    @Value("${razorpay.keySecret}")
    private String keySecret;
    @Autowired
    CourseRepo repo;
    @Autowired
    AuthRepo ar;



    public Order createOrder(PaymentRequest req) throws RazorpayException {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        CustomUserDetails customUserDetails = (CustomUserDetails) auth.getPrincipal();
        Users user = customUserDetails.getUser();

        Course course = repo.findById(req.getCourseId()).orElseThrow(() -> new CourseNotFoundException("Course Not found"));

        RazorpayClient client = new RazorpayClient(keyId, keySecret);
        JSONObject options = new JSONObject();
        options.put("amount", req.getAmount() * 100);
        options.put("currency", "INR");
        options.put("receipt", "txn_" + System.currentTimeMillis());
        options.put("payment_capture", 1);
        options.put("notes", new JSONObject().put("courseId", req.getCourseId())
                .put("userId", user.getId()));

        return client.orders.create(options);
    }

    public void verifyPaymentSignature( String order_id, String payment_id,String signature) throws RazorpayException {
        boolean isPaymentValid = verifyPayment(order_id,payment_id,signature);
        if(isPaymentValid){
            RazorpayClient client = new RazorpayClient(keyId,keySecret);
            Payment payment = client.payments.fetch(payment_id);
            JSONObject notes = payment.get("notes");
            Course course = repo.findById(Integer.parseInt(notes.getString("courseId"))).orElseThrow(()-> new CourseNotFoundException("Course not found"));
            Users user = ar.findById(Integer.parseInt(notes.getString("userId"))).orElseThrow(()-> new UserNotFoundException("User not found"));
            course.getStudentsEnrolled().add(user);
            repo.save(course);
        }else{
            throw new PaymentInvalidException("Payment not valid");
        }
    }


    public boolean verifyPayment(String orderId, String paymentId, String razorpaySignature) {

        try {
            String data = orderId + "|" + paymentId;

            SecretKeySpec secretKeySpec = new SecretKeySpec(keySecret.getBytes(), "HmacSHA256");
            Mac mac = Mac.getInstance("HmacSHA256");
            mac.init(secretKeySpec);

            byte[] hashBytes = mac.doFinal(data.getBytes());
            String generatedSignature = new String(Hex.encodeHex(hashBytes));;

            return generatedSignature.equals(razorpaySignature);
        } catch (Exception e) {
            throw new RuntimeException("Error while verifying payment signature", e);
        }
    }
}
