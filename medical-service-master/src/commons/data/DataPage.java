package commons.data;

import lombok.Data;
import system.domain.User;

import java.io.Serializable;
import java.util.List;
@Data
public class DataPage<T> implements Serializable {
    private List<T> content;
    private long totalCount;
    private long pageNumber;
    private long pageSize;
    private DataPage(){

    }
    public long getTotalPage(){
        return totalCount%pageSize==0?totalCount/pageSize:totalCount/pageSize+1;
    }
    public static<T> DataPage<T> createDataPage(List<T> content,long pageNumber,long pageSize,long totalCount){
        DataPage<T> dataPage = new DataPage<>();
        dataPage.setPageSize(pageSize);
        dataPage.setPageNumber(pageNumber);
        dataPage.setContent(content);
        dataPage.setTotalCount(totalCount);
        return dataPage;
    }

}
