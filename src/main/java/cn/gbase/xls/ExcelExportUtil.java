package cn.gbase.xls;

import java.io.OutputStream;
import java.net.URLEncoder;
import java.util.List;

import javax.servlet.http.HttpServletResponse;

import org.apache.poi.hssf.usermodel.HSSFCell;
import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFFont;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.hssf.util.Region;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.util.CellRangeAddress;

import cn.gbase.xls.ExcelExportVO.CellStyle;
import cn.gbase.xls.ExcelExportVO.OtherInfo;
import cn.gbase.xls.ExcelExportVO.RowStyle;



/**
 * 导出XLS 工具类
 * @author 庞
 *
 */
public class ExcelExportUtil {
	
	public static void main(String[] args) throws Exception{
/*		ExcelAutoExportVO vo = new ExcelAutoExportVO();
		List<RowStyle> rowList = new ArrayList<RowStyle>();
		RowStyle rs = vo.new RowStyle();
		
		CellStyle cs1 = vo.new CellStyle();
		cs1.setData("年级");
		cs1.setRowspan(2);
		cs1.setColspan(2);
		rs.getCellStyleList().add(cs1);
		CellStyle cs2 = vo.new CellStyle();
		cs2.setData("班级");
		cs2.setRowspan(1);
		cs2.setColspan(2);
		rs.getCellStyleList().add(cs2);
		
		rowList.add(rs);
		
		RowStyle rs2 = vo.new RowStyle();
		CellStyle cs3 = vo.new CellStyle();
		cs3.setData("年级");
		cs3.setRowspan(1);
		cs3.setColspan(1);
		CellStyle cs4 = vo.new CellStyle();
		cs4.setData("班级");
		cs4.setRowspan(1);
		cs4.setColspan(1);
		
		rs2.getCellStyleList().add(cs3);
		rs2.getCellStyleList().add(cs4);
		rs2.getCellStyleList().add(cs3);
		rs2.getCellStyleList().add(cs4);
		
		rowList.add(rs2);
		
		vo.setHeadStyleList(rowList);
		
		rowList = new ArrayList<RowStyle>();
		rs = vo.new RowStyle(); 
		
		CellStyle cs11 = vo.new CellStyle();
		cs11.setData("数据");
		cs11.setRowspan(2);
		cs11.setColspan(2);
		rs.getCellStyleList().add(cs11);
		
		CellStyle cs22 = vo.new CellStyle();
		cs22.setData("数据");
		cs22.setRowspan(2);
		cs22.setColspan(2);
		rs.getCellStyleList().add(cs22);
		
		CellStyle cs33 = vo.new CellStyle();
		cs33.setData("数据");
		cs33.setRowspan(2);
		cs33.setColspan(2);
		rs.getCellStyleList().add(cs33);
		
		CellStyle cs44 = vo.new CellStyle();
		cs44.setData("数据");
		cs44.setRowspan(2);
		cs44.setColspan(2);
		rs.getCellStyleList().add(cs44);
		rowList.add(rs);
		
		vo.setRowStyleList(rowList);
		OtherInfo oi = vo.new OtherInfo();
		oi.setName("年级");
		oi.setValue("七");
		
		vo.getOtherInfoList().add(oi);
		vo.getOtherInfoList().add(oi);
		vo.getOtherInfoList().add(oi);
		vo.getOtherInfoList().add(oi);
		vo.getOtherInfoList().add(oi);
		
		List<ExcelAutoExportVO> voList = new ArrayList<ExcelAutoExportVO>();
		voList.add(vo);
		voList.add(vo);
		voList.add(vo);
		voList.add(vo);
		voList.add(vo);
		voList.add(vo);
		voList.add(vo);
		HSSFWorkbook wb = ExcelAutoExportUtil.ExamXLSExportUtil(voList,null);
		OutputStream os = new FileOutputStream(new File("D:\\xxx.xls"));
		wb.write(os);
		*/
		
	}
	
	/*VO对象写入XLS文件*/
	public static HSSFWorkbook ExamXLSExportUtil(List<ExcelExportVO> clearingExamStudentCourseVOList,HttpServletResponse response) throws Exception{
		if(null == clearingExamStudentCourseVOList ||  clearingExamStudentCourseVOList.size() == 0){
			throw new Exception();
		}
		
		HSSFWorkbook wb = new HSSFWorkbook();
		
		//加载工作簿
		HSSFSheet sheet = wb.createSheet();
		
		/*文档对象当前激活行*/
		int wbActiveRow = 0;
		/*wb.setSheetName(0, fileName);*/
		for(ExcelExportVO excelAutoExportVO : clearingExamStudentCourseVOList){
			/*如果VO对象为null继续下一个*/
			if(null == excelAutoExportVO ){
				continue;
			}
			List<RowStyle>  headList = excelAutoExportVO.getHeadStyleList();
			List<RowStyle> dataList = excelAutoExportVO.getRowStyleList();
			List<OtherInfo> otherList = excelAutoExportVO.getOtherInfoList();
			
			/*临时行对象*/
			RowStyle rs = null;
			/*临时列对象*/
			CellStyle cs = null;
			
			/*头部信息 每行 显示数量*/
			int infoNum = 4;
			
			/*每行显示4项数据*/
			int otherInfoLen = ((otherList.size() % infoNum)== 0 ) ? (otherList.size() / infoNum) : (otherList.size() % infoNum)+ 1 ;
			
			/*表格开始位置*/
			int rowInit = wbActiveRow + otherInfoLen;
			int cellInit = 0 ;
			
			/*表格【表头】最大行数*/
			int maxRowLenght = 0 ;
			/*表格最大列数 【整表通用】*/
			int maxCellLenght = 0 ;
			
			/*显示表头信息*/
			if(null != otherList && otherList.size()>0){
				HSSFRow row = null;//sheet.createRow(wbActiveRow);
				for(int i = 0,j = 0 ;i<otherList.size();i++,j++){
					OtherInfo oi = (OtherInfo)otherList.get(i);
					if(null == oi){
						continue;
					}
					
					if((i) % 4 == 0){
						row = sheet.createRow(wbActiveRow++);
						/*换行，行标志位清零*/
						j = 0;
					}

					HSSFCell cellName = row.createCell(j++);
					HSSFCell cellValue = row.createCell(j);
					cellName.setCellValue((null == oi.getName()) ? "" :oi.getName());
//					cellName.setCellStyle(setWorkbookTitleStyle(wb));
					cellValue.setCellValue((null == oi.getValue())? "" : oi.getValue());

				}
			}
			
			/*表头信息存在*/
			if(null != headList && headList.size() > 0){
				for(int i = 0; i< headList.size();i++){
					rs = (RowStyle)headList.get(i);
					int tempMaxRow = 0 ;
					/*判断行记录是否存在*/
					if(null != rs && rs.getCellStyleList().size() > 0){
						for(int j = 0; j < rs.getCellStyleList().size();j++){
							cs = (CellStyle)rs.getCellStyleList().get(j);
							tempMaxRow = Math.max(tempMaxRow, cs.getRowspan());
							if(i == 0){
								maxCellLenght += cs.getColspan();
							}
						}
					}
					maxRowLenght+= tempMaxRow;
				}
				
				/*表头最大行数  +　表头信息行数*/
				maxRowLenght += rowInit - 1;
				
				/*实例化XLS表头部分所有的行列*/
				for(int i = rowInit ; i<=maxRowLenght; i++){
					HSSFRow hssfRow = sheet.createRow(i);
					for(int j = 0 ; j <= maxCellLenght ; j++){
						hssfRow.createCell(j);
					}
				}
				
				int rowMax = 0;
				boolean flg =false;
				/*写入数据*/
				for(int i = 0; i< headList.size();i++){
					rs = (RowStyle)headList.get(i);
					int tempRow = -1;
					/*判断行记录是否存在*/
					if(null != rs && rs.getCellStyleList().size() > 0){
						/*建立xls第一行*/
						rowInit += (flg ? 1 : rowMax);
						HSSFRow row = sheet.getRow(rowInit);
						flg = false;
						rowMax = 0;
						/*循环遍历表格内容*/
						for(int j = 0; j < rs.getCellStyleList().size();j++){
							HSSFCell cell = row.getCell(cellInit);
							cs = (CellStyle)rs.getCellStyleList().get(j);
							if(null != cs && null != cs.getData()){
								if(cs.getFlg() != 0){
									String d = cs.getData()+"";
									cell.setCellValue(d);
									sheet.setColumnWidth( cellInit,  getCellWidth(d.equals("0") ? "自动宽度" : d));
									sheet.addMergedRegion(new Region((short)rowInit,(short)cellInit,(short)rowInit+cs.getRowspan()-1,(short)(cellInit+cs.getColspan()-1)));
									cellInit += cs.getColspan();
									rowMax = Math.max(rowMax, cs.getRowspan());
									/*判断是否所有列都合并同样的行数*/
									if(j == 0){
										tempRow = cs.getRowspan();
									}else{
										if(tempRow != cs.getRowspan()){
											flg = true;
										}
									}
								}else{
									/*判断是否为合并后的单元格*/
									if(isMergedRegion(sheet,rowInit,cellInit)){
										cellInit += cs.getColspan();
									}else{
										continue;
									}
								}
							}
						}
					}else{
						continue;
					}
					cellInit = 0;
					//rowInit+= rowMax;
				}
				
				/*给表头添加样式*/
				HSSFCellStyle headStyle = setWorkbookTitleStyle(wb,null);
				for(int i=wbActiveRow;i<=rowInit;i++){
					HSSFRow row = sheet.getRow(i);
					for(int j=0;j<maxCellLenght ;j++){
						HSSFCell cell = row.getCell(j);
						cell.setCellStyle(headStyle);
					}
					wbActiveRow++;
				}

				/*重新初始化行信息*/
				rowInit = wbActiveRow;
			}
			
			/*数据信息存在 表头信息【暂】不执行 合并行列动作*/
			if(null != dataList && dataList.size() > 0){
				maxRowLenght = 0 ;
				maxCellLenght = 0;
				/*遍历所有表格*/
				for(int i=0;i<dataList.size();i++){
					int tempMaxRow = 0 ;
					RowStyle r = dataList.get(i);
					if(null != r && r.getCellStyleList().size() > 0){
						for(int j = 0;j < r.getCellStyleList().size();j++){
							cs = (CellStyle)r.getCellStyleList().get(j);
							tempMaxRow = Math.max(tempMaxRow, cs.getRowspan());
							if(i == 0){
								maxCellLenght += cs.getColspan();
							}
						}
						maxRowLenght+= tempMaxRow;
					}
				}
				
				maxRowLenght += rowInit - 1;
				
				/*实例化XLS数据部分所有的行列*/
				for(int i = rowInit ; i<=maxRowLenght; i++){
					HSSFRow hssfRow = sheet.createRow(i);
					for(int j = 0 ; j <= maxCellLenght ; j++){
						hssfRow.createCell(j);
					}
				}
				
				boolean flg =false;
				int rowMax = 0;
				/*生成表体样式*/
				HSSFCellStyle headStyle = setWorkbookTitleStyle(wb, null);
				HSSFCellStyle bodyStyle = setWorkbookBodyStyle(wb, null);
				for(int i=0;i<dataList.size();i++){
					/*重置列索引*/
					cellInit = 0;
					rs = dataList.get(i);
					int tempRow = -1;
					if(null != rs){
						rowInit += (flg ? 1 : rowMax);
						flg = false;
						rowMax = 0;
						//rowInit = wbActiveRow+i;
						HSSFRow row = sheet.getRow(rowInit);
						for(int j = 0;j < rs.getCellStyleList().size();j++){
							cs = rs.getCellStyleList().get(j);
							if(null != cs && null != cs.getFlg() && cs.getFlg() != 0){
								HSSFCell cell = row.getCell(cellInit);
								cell.setCellValue((null == cs.getData())? "" : cs.getData()+"" );
								/*如果是标题，给样式*/
								if(cs.getFlg() == 1){
									cell.setCellStyle(headStyle);
								}else if(cs.getFlg() == 2){
									cell.setCellStyle(bodyStyle);
								}
								sheet.addMergedRegion(new Region((short)rowInit,(short)cellInit,(short)rowInit+cs.getRowspan()-1,(short)(cellInit+cs.getColspan()-1)));
								rowMax = Math.max(rowMax, cs.getRowspan());
								/*判断是否所有列都合并同样的行数*/
								if(j == 0){
									tempRow = cs.getRowspan();
								}else{
									if(tempRow != cs.getRowspan()){
										flg = true;
									}
								}
								cellInit+=cs.getColspan();
								//cellInit++;
							}
						}
					}
				}
			}
			wbActiveRow = sheet.getLastRowNum();
			wbActiveRow++;
			wbActiveRow++;
		}
		return wb;
	}
	
	/**
	 * 作废
	 * @param wbList
	 * @param flg 0：合并在第一个sheet页面   1：新sheet页
	 * @return
	 * @throws Exception
	 */
	public static HSSFWorkbook mergeHSSFWorkbook(List<HSSFWorkbook> wbList , int flg) throws Exception{
		if(null == wbList || wbList.size() == 0){
			throw new Exception();
		}
		HSSFWorkbook wb = new HSSFWorkbook();
		HSSFSheet sheet = null;
		if(flg == 0){
			/*记录当前行号*/
			int initRowNum = 0;
			for(int i = 0;i<wbList.size();i++){
				sheet = wb.createSheet();
				HSSFWorkbook tempWb = (HSSFWorkbook)wbList.get(i);
				
				
				if(tempWb !=null){
					HSSFSheet tempSheet = tempWb.getSheetAt(0);
					/*当前文档最后一行*/
					int rowNum = tempSheet.getLastRowNum();
					
					/*当前文档一共多少列 按最后一行计算*/
					int cellNum = tempSheet.getRow(rowNum).getLastCellNum();
					
					int sheetMergerCount = tempSheet.getNumMergedRegions(); 
					for (int r = 0; r < sheetMergerCount; r++) {  
						Region mergedRegionAt = tempSheet.getMergedRegionAt(r);  
						mergedRegionAt.setRowFrom(initRowNum);
						mergedRegionAt.setRowTo(rowNum);
						sheet.addMergedRegion(mergedRegionAt); 
					 } 
					
					/*文档行循环*/
					for(int j = initRowNum,k = 0 ;j<initRowNum + rowNum ;j++,k++){
						HSSFRow row = sheet.createRow(j);
						/*获取文档对象行*/
						HSSFRow rowTemp = tempSheet.getRow(k);
						if(null == rowTemp ){
							continue;
						}
						/*文档列循环*/
						for(int h = 0; h<cellNum;h++){
							HSSFCell cell = row.createCell(h);
							HSSFCell cellTemp = rowTemp.getCell(h);
							
							cell.getCellStyle().cloneStyleFrom(cellTemp.getCellStyle());
							/*将指定文档内容写如新文档*/
							cell.setCellValue(cellTemp.getStringCellValue());
						}
						initRowNum++;
					}
					
				}
			}
			
		}else if(flg == 1){
			
		}
		return wb;
	}
	
	/*下载XLS*/
	public static void downLoadXLS(HSSFWorkbook wb , HttpServletResponse response,String xlsName) throws Exception{
		if(null == wb ){
			System.err.println("POI对象不能为null");
			throw new NullPointerException();
		}
		if(null == response){
			throw new Exception();
		}
        // 清空response
        response.reset();
        // 设置response的Header
        OutputStream os = response.getOutputStream();
        response.setContentType("application/octet-stream");
		String encodeFileName = URLEncoder.encode((null != xlsName)? xlsName : "为什么不给名", "UTF-8");
        response.addHeader("Content-disposition","inline; filename="+encodeFileName+".xls");//设置下载的文件名
        response.setContentType("application/vnd.ms-excel");//设置页面以excel打开并弹出对话框保存
		wb.write(os);
		
		os.flush();
		os.close();
	}
	
	
	/**
	 * 设置标题样式
	 * @param wb
	 * @return
	 */
	public static HSSFCellStyle setWorkbookTitleStyle(HSSFWorkbook wb,HSSFCellStyle... styles){
		HSSFCellStyle style = null;
		if(null == styles || styles.length <= 0){
			style = wb.createCellStyle();
		}else{
			style = styles[0];
		}
		//设置这些样式
		style.setAlignment(HSSFCellStyle.ALIGN_CENTER);
		style.setVerticalAlignment(HSSFCellStyle.VERTICAL_CENTER);
		//生成一个字体
		HSSFFont font=wb.createFont();
		font.setColor(HSSFColor.BLACK.index);
		font.setFontName("宋体");
		font.setFontHeightInPoints((short)13);
	    font.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
		//把字体应用到当前的样式
		style.setFont(font);
		return style;
	}
	
	/**
	 * 设置内容样式
	 * @param wb
	 * @return
	 */
	public static HSSFCellStyle setWorkbookBodyStyle(HSSFWorkbook wb,HSSFCellStyle... styles){
		HSSFCellStyle style = null;
		if(null == styles || styles.length <= 0){
			style = wb.createCellStyle();
		}else{
			style = styles[0];
		}
		
		//设置这些样式
		style.setAlignment(HSSFCellStyle.ALIGN_CENTER);
		style.setVerticalAlignment(HSSFCellStyle.VERTICAL_CENTER);
		//生成一个字体
		HSSFFont font=wb.createFont();
		font.setColor(HSSFColor.BLACK.index);
		font.setFontName("宋体");
		font.setFontHeightInPoints((short)11);
//		font.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
		//把字体应用到当前的样式
		style.setFont(font);
		
		return style;
	}
	/*背景色单元格*/
	public static HSSFCellStyle setWorkbookBodyStyle(HSSFWorkbook wb,short index,HSSFCellStyle... styles){
		HSSFCellStyle style = null;
		if(null == styles || styles.length <= 0){
			style = wb.createCellStyle();
		}else{
			style = styles[0];
		}
		/*背景色*/
		style.setFillForegroundColor(index);
		style.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
		
		//设置这些样式
		style.setAlignment(HSSFCellStyle.ALIGN_CENTER);
		style.setVerticalAlignment(HSSFCellStyle.VERTICAL_CENTER);
		//生成一个字体
		HSSFFont font=wb.createFont();
		font.setColor(HSSFColor.BLACK.index);
		font.setFontName("宋体");
		font.setFontHeightInPoints((short)11);
		//font.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
		//把字体应用到当前的样式
		style.setFont(font);
		
		return style;
	}
	
	
	/*加边框*/
	public static org.apache.poi.ss.usermodel.CellStyle setExcelBorder(org.apache.poi.ss.usermodel.CellStyle cellStyle){
		// 设置单元格边框
		short border = org.apache.poi.ss.usermodel.CellStyle.BORDER_THIN;
		cellStyle.setBorderBottom(border); // 底部边框
		cellStyle.setBottomBorderColor(IndexedColors.BLACK.getIndex()); // 底部边框颜色
		         
		cellStyle.setBorderLeft(border);  // 左边边框
		cellStyle.setLeftBorderColor(IndexedColors.BLACK.getIndex()); // 左边边框颜色
		         
		cellStyle.setBorderRight(border); // 右边边框
		cellStyle.setRightBorderColor(IndexedColors.BLACK.getIndex());  // 右边边框颜色
		         
		cellStyle.setBorderTop(border); // 上边边框
		cellStyle.setTopBorderColor(IndexedColors.BLACK.getIndex());  // 上边边框颜色
		
		return cellStyle;
	}
	
	/*设置合并区域样式*/
	public static void setRegionStyle(HSSFSheet sheet, CellRangeAddress region , org.apache.poi.ss.usermodel.CellStyle cs) {
		
        for (int i = region.getFirstRow(); i <= region.getLastRow(); i ++) {
            Row row = sheet.getRow(i);
            if(region.getFirstColumn()!=region.getLastColumn()){
	            for (int j = region.getFirstColumn(); j <= region.getLastColumn(); j++) {
	                Cell cell = row.getCell((short)j);
	                if(cell == null){
	                	cell = row.createCell((short)j);
	                }
	                cell.setCellStyle(cs);
	            }
            }
        }
 }
	
	/**
	* 判断指定的单元格是否是合并单元格
	* @param sheet
	* @param row
	* @param column
	* @return
	*/
	public static boolean isMergedRegion(Sheet sheet , int row , int column){
		//获取合并单元格的数量
		int sheetMergeCount = sheet.getNumMergedRegions();
		for(int i = 0 ; i < sheetMergeCount ; i++ ){
			CellRangeAddress ca = sheet.getMergedRegion(i);
			int firstColumn = ca.getFirstColumn();
			int lastColumn = ca.getLastColumn();
			int firstRow = ca.getFirstRow();
			int lastRow = ca.getLastRow();
			if(row >= firstRow && row <= lastRow){//存在合并单元格
				if(column >= firstColumn && column <= lastColumn){
					return true ;
				}
			}
		}
		return false ;
	}
	
	/*获取表格列宽*/
	public static int getCellWidth(String cellData){
		
		if(null == cellData){
			return 0;
		}
		return cellData.length() * 4 * 256;
	}
	
	/**
	 * 获取表格行高
	 * @param rowHeight
	 * @return
	 */
	public static int getRowHeight(Integer rowHeight){
		
		if(null == rowHeight){
			return 0;
		}
		return rowHeight * 20;
	}
}
