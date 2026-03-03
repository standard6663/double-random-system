package www.susing.cn.doublerandomsystem.util;

import lombok.Data;

import java.io.Serializable;

/**
*describe:
*分页工具类
*@author yq
*@date 2019/6/20
*/
@Data
public class PageInfo<T> implements Serializable {
	private static final long serialVersionUID = 1L;
	private int pageSize = 10;
	private int pageNumber = 1;
	private long total;
	private T data;
	
	public PageInfo(){
		
	}

	public PageInfo(int pageNumber,int pageSize){
		this.pageNumber=pageNumber;
		this.pageSize=pageSize;
	}

	public void setTotal(long total) {
		this.total = total;
	}

	public int getPageNumber() {
		return pageNumber;
	}

	public int getPageSize() {
		return pageSize;
	}
}
