package commons.data;

import org.apache.commons.lang3.StringUtils;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

public class TestDataPage {
    @Test
    public void testCreateDataPage() {
        List<String> uerList=new ArrayList<>();
        long pageNumber=1;
        long pageSize=10;
        long totalPages=15;
        for (int i = 0; i < totalPages; i++) {
            uerList.add("a"+i);

        }
        DataPage<String> dataPage=DataPage.createDataPage(uerList,pageNumber,pageSize,totalPages);
        Assertions.assertEquals(2,dataPage.getTotalPage());
    }
    @Test
    public void testStringUtils(){
        Assertions.assertFalse(StringUtils.isNotBlank(null));
        Assertions.assertFalse(StringUtils.isNotBlank(""));
        Assertions.assertFalse(StringUtils.isNotBlank("    "));
    }
}
