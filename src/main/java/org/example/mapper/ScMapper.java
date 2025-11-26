package org.example.mapper;

import org.apache.ibatis.annotations.Param;
import org.example.table.Sc;

import java.util.List;

public interface ScMapper {
    List<Sc>selectScALL();
    void deleteSc(String sno,String cno);
    void insertSc(Sc sc);
    void updateSc(@Param("sno") String sno, @Param("cno")String cno, @Param("semester") String semester);
}
