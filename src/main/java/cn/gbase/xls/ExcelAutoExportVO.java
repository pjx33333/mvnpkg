package cn.gbase.xls;

import java.util.ArrayList;
import java.util.List;

/**
 * 学生考试科目显示对象【数据仓库】
 * @author 庞
 *
 */
public class ExcelAutoExportVO {
	
	/*VO对象名称、XLS文件名*/
	private String tableName="";

	/*表格信息*/
	private List<OtherInfo> otherInfoList = new ArrayList<OtherInfo>();
	
	/*表头显示样式集合*/
	List<RowStyle> headStyleList = new ArrayList<RowStyle>();

	/*内容显示样式集合*/
	List<RowStyle> rowStyleList = new ArrayList<RowStyle>();
	
	
	/*表头显示信息*/
	public class OtherInfo{
		/*标题*/
		private String name;
		/*内容*/
		private String value;
		public String getName() {
			return name;
		}
		public void setName(String name) {
			this.name = name;
		}
		public String getValue() {
			return value;
		}
		public void setValue(String value) {
			this.value = value;
		}
		
	}
	
	/**
	 * 页面显示【行】记录
	 * @author 庞
	 *
	 */
	public class RowStyle{
		/*是否是表头*/
		private boolean headFlg=false;
		/*行内所有的列*/
		private List<CellStyle> cellStyleList = new ArrayList<CellStyle>();


		public boolean isHeadFlg() {
			return headFlg;
		}

		public void setHeadFlg(boolean headFlg) {
			this.headFlg = headFlg;
		}

		public List<CellStyle> getCellStyleList() {
			return cellStyleList;
		}

		public void setCellStyleList(List<CellStyle> cellStyleList) {
			this.cellStyleList = cellStyleList;
		}
		
	}
	
	/**
	 * 页面显示【列】样式
	 * @author 庞
	 *
	 */
	public class CellStyle{
		/*显示标记：0:隐藏;1:标题;2:内容*/
		private Integer flg = 2;
		/*显示内容*/
		private String data= "";
		/*合并行*/
		private Integer rowspan = 1;
		/*合并列*/
		private Integer colspan = 1;
		/*着重显示*/
		private String color = "";
		public Integer getFlg() {
			return flg;
		}
		public void setFlg(Integer flg) {
			this.flg = flg;
		}
		
		public String getData() {
			return data;
		}
		public void setData(String data) {
			this.data = data;
		}
		public Integer getRowspan() {
			return rowspan;
		}
		public void setRowspan(Integer rowspan) {
			this.rowspan = rowspan;
		}
		public Integer getColspan() {
			return colspan;
		}
		public void setColspan(Integer colspan) {
			this.colspan = colspan;
		}
		public String getColor() {
			return color;
		}
		public void setColor(String color) {
			this.color = color;
		}
		
		
	}
	
	

	public List<RowStyle> getHeadStyleList() {
		return headStyleList;
	}

	public void setHeadStyleList(List<RowStyle> headStyleList) {
		this.headStyleList = headStyleList;
	}

	public List<RowStyle> getRowStyleList() {
		return rowStyleList;
	}

	public void setRowStyleList(List<RowStyle> rowStyleList) {
		this.rowStyleList = rowStyleList;
	}


	public String getTableName() {
		return tableName;
	}

	public void setTableName(String tableName) {
		this.tableName = tableName;
	}

	public List<OtherInfo> getOtherInfoList() {
		return otherInfoList;
	}

	public void setOtherInfoList(List<OtherInfo> otherInfoList) {
		this.otherInfoList = otherInfoList;
	}
	
}
