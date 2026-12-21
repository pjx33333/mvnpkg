package cn.gbase.xls;

import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;


import org.apache.poi.hssf.usermodel.HSSFWorkbook;

import cn.gbase.xls.ExcelExportVO.CellStyle;
import cn.gbase.xls.ExcelExportVO.RowStyle;
import com.popmy.pmy.sbc.entity.SbcCommunity;
import com.popmy.pmy.sbc.entity.SbcCommunityOption;

/**
 * 导出Excel【根据模版】
 * @author 庞
 *
 */
public class ExcelExport {
	/*日期格式*/
	SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
    SimpleDateFormat sdf2 = new SimpleDateFormat("yyyy-MM-dd H:m:s");
    
    /*浮点格式*/
    DecimalFormat df = new DecimalFormat("######0.00");

    /**
     * 获取导出POIWorkbook对象
     * @param headers headers
     * @param dataList fields
     * @param fields dataList
     * @return
     * @throws Exception
     */
    public HSSFWorkbook getWorkbook(String[] headers,String[] fields,List<?> dataList) throws Exception{
    	return getWorkbook(Arrays.asList(headers),Arrays.asList(fields),dataList);
    }
	/**
	 * 获取导出POIWorkbook对象
	 * @param headers headers
	 * @param dataList fields
	 * @param fields dataList
	 * @return
	 * @throws Exception
	 */
	public HSSFWorkbook getWorkbook(List<String> headers,List<String> fields,List<?> dataList) throws Exception{
		List<ExcelExportVO> voList = new ArrayList<ExcelExportVO>();
		ExcelExportVO vo = new ExcelExportVO();
		List<RowStyle> rowHeadList = new ArrayList<RowStyle>();
		List<RowStyle> rowDataList = new ArrayList<RowStyle>();
		RowStyle rs = vo.new RowStyle();
		
		/*表头*/
		for(String h : headers){
			CellStyle cs = vo.new CellStyle();
			cs.setData(h);
			rs.getCellStyleList().add(cs);
		}
		rowHeadList.add(rs);
		vo.setHeadStyleList(rowHeadList);
		
		/*数据*/
		for(Object obj : dataList){
			rs = vo.new RowStyle(); 
			/*属性*/
			for(String field : fields){	
				CellStyle cs = vo.new CellStyle();
				cs.setData(getData(obj,field));
				rs.getCellStyleList().add(cs);
			}
			rowDataList.add(rs);
		}
		
		vo.setRowStyleList(rowDataList);

		voList.add(vo);
		return ExcelExportUtil.ExamXLSExportUtil(voList,null);
	}
	
	/**
	 * 获取数据
	 * @param obj
	 * @param field
	 * @return
	 * @throws Exception
	 */
	private String getData(Object obj,String field) throws Exception{
		String resultData = null;
		String[] fields = field.split("\\.");
		for(int i = 0;i<fields.length;i++){
			Object o =  getObject(obj,fields[i]);
			if(i < (fields.length -1)){
				obj = o;
			}else{
				if(o instanceof Date){
					resultData = sdf.format(o);
				}else if(o instanceof Double){
					resultData = (String) df.format(o);
				}else if(o instanceof Integer){
					resultData = String.valueOf(o);
				}else{
					resultData = (String) o;
				}
			}
			
		}
		
		return resultData;
	}
	
	/**
	 * 执行方法
	 * @param obj
	 * @param f
	 * @return
	 * @throws Exception
	 */
	private Object getObject(Object obj,String f) throws Exception{
		f = new StringBuffer(f.substring(0, 1).toUpperCase()).append(f.substring(1, f.length())).toString();
		return obj.getClass().getMethod("get"+f).invoke(obj);
	}
	
	public static void main(String[] args) throws Exception{
		ExcelExport ee = new ExcelExport();
		/*	设置表头*/
		String[] headers = {"主键","开始日期","子对象"};
		
		String[] fields = {"id","classStartDate","sbcCommunityOption.id"};
		
		List<SbcCommunity> dataList = new ArrayList<SbcCommunity>();
		for(int i = 0 ;i<10;i++){
			SbcCommunity sc = new SbcCommunity();
			sc.setId("我"+i);
			sc.setClassStartDate(new Date());
			
			SbcCommunityOption sbcCommunityOption = new SbcCommunityOption(); 
			sbcCommunityOption.setId("3333");
			sc.setSbcCommunityOption(sbcCommunityOption);
			
			dataList.add(sc);
		}
		
		HSSFWorkbook wb = ee.getWorkbook(headers, fields, dataList);
		
		/*导出到文件*/
		OutputStream os = new FileOutputStream(new File("D:\\xxx.xls"));
		wb.write(os);
		/*导出到浏览器*/
		//ExcelAutoExportUtil.downLoadXLS(wb , response,"");
	}
	
	
}