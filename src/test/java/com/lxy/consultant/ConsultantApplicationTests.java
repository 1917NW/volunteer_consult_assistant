package com.lxy.consultant;

import com.lxy.pojo.Reservation;
import com.lxy.repository.ReservationMapper;
import io.milvus.param.R;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDateTime;

@SpringBootTest
class ConsultantApplicationTests {

    @Resource
    private ReservationMapper  reservationMapper;


}
