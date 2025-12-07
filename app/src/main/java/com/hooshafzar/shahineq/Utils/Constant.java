package com.hooshafzar.shahineq.Utils;

import android.os.SystemProperties;

import com.hooshafzar.shahineq.R;

public class Constant {
	public static final String EQ_MODE_TABLE = "EQ_MODE";
	public static final String EQ_MODE_NAME = "2313eqmode_item";
	public static final String EQ_MODE_VALUE_TABLE = "EQ_VALUE_USER";
	public static final String EQ_MODE_VALUE_NAME = "eqmode_value";
	public static final int EQ_TYPE_12 = 12;
	public static final int EQ_TYPE_36 = 36;
	public static final int EQ_2313 = 3;
	public static final int EQ_4 = 4;   //27段DSP
	public static final int EQ_5 = 5;   //暂未使用
	public static final int EQ_ROHM = 6;//罗姆DSP
	public static final int EQ_AK7602 = 7;//AK7602 DSP
	public static final int EQ_AK7604 = 8;//AK7602 DSP
	public static final int EQ_PHDSP460= 460;//PH460 DSP
	public static final int EQ_PHDSP810 = 810;//PH810 DSP
	public static final int EQ_VALUE_SEND_DATE = 0xff11;//罗姆DSP
	public static final int EQ_NUMBER_AK7602 = 48; //分成48段

	//SharedPreferencesUtils命名类
	public static final String SPFile = "eqcfg";
	public static final String SPExport = "eqExport";
	public static final String NormalEQValues = "NormalEQValues";
	public static final String ROHMSurrondX = "ROHMSurrondX";
	public static final String ROHMSurrondY = "ROHMSurrondY";
	public static final String ROHMcustomValues = "ROHMcustomValues";

	public static final String AK7602SurrondX = "AK7602SurrondX";
	public static final String AK7602SurrondY = "AK7602SurrondY";
	public static final String AK7602custom_mode = "AK7602custom_mode";
	public static final String AK7602customValues = "AK7602customValues";
	public static final String AK7602customQValues ="AK7602customQValues";
	public static final String AK7602customValues2 ="AK7602customValues2";
	public static final String AK7602customQValues2 ="AK7602customQValues2";

	public static final String AK7604TOUCHINDEX = "AK7604touchIndex";
	public static final String AK7604Currentmode = "AK7604current_mode";
	public static final String AK7604CurrentSelector = "AK7604custom_mode_selector";
	public static final String AK7604SurrondMode = "AK7604SurrondMode";
	public static final String AK7604SurrondX = "AK7604SurrondX";
	public static final String AK7604SurrondY = "AK7604SurrondY";
	public static final String AK7604ZoneX = "AK7604ZONEX";
	public static final String AK7604ZoneY = "AK7604ZONEY";
	public static final String AK7604customValues = "AK7604customValues";
	public static final String AK7604customQValues ="AK7604customQValues";
	public static final String AK7604customValues2 ="AK7604customValues2";
	public static final String AK7604customQValues2 ="AK7604customQValues2";

	//eq类型：罗姆DSP：6 pt2313:3
	public static int eqType = 0;
	//eq界面进度条段数 12段或者36段
	public static int eqNum = SystemProperties.getInt("persist.tw.eq.num", 36);
	public static int[] mEQMode_normal = new int[] { R.string.normal,
			R.string.jazz, R.string.pop, R.string.classical, R.string.rock,
			R.string.news, R.string.urban,R.string.techno };
	public static int[] mEQMode_rohm = new int[] { R.string.user, R.string.normal,
			R.string.jazz, R.string.pop, R.string.classical, R.string.rock,
			R.string.soft, R.string.vocal,R.string.heavy_metal };

	public static int[] mEQMode_7602 = new int[] {R.string.normal,
			R.string.jazz, R.string.pop, R.string.classical, R.string.rock,
			R.string.soft, R.string.vocal,R.string.heavy_metal };

	public static final int[][] modeValues_eq_12 = {
			{7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7},// 自定义
			{7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7},// 普通
			{6, 8, 10, 13, 12, 10, 8, 4, 6, 8, 11, 10},// 爵士
			{8, 11, 13, 11, 5, 7, 7, 8, 9, 6, 9, 13},// 流行
			{6, 9, 11, 13, 9, 7, 6, 6, 9, 11, 9, 11}, // 古典
			{10, 13, 9, 6, 7, 6, 9, 7, 9, 12, 13, 7}, // 摇滚
			{5, 7, 12, 9, 7, 6, 9, 11, 9, 10, 8, 5}, // 新闻
			{7, 9, 7, 13, 7, 9, 11, 10, 7, 9, 8, 7}, // 城市
			{7, 9, 12, 8, 10, 11, 9, 7, 10, 13, 7, 4} // 电子
	};
	public static final int[][] modeValues_eq_36 = {
			{7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7},// 普通
			{5, 6, 7, 6, 8, 10, 9, 10, 11, 12, 13, 14, 13, 12, 11, 9, 10, 11, 10, 8, 6, 5, 4, 3, 5, 6, 7, 6, 8, 10, 9, 11, 13, 12, 10, 8},// 爵士
			{9, 8, 7, 9, 11, 9, 10, 13, 10, 12, 11, 10, 8, 5, 4, 6, 7, 8, 9, 7, 9, 10, 8, 10, 11, 9, 7, 5, 6, 8, 7, 9, 7, 9, 13, 11},// 流行
			{7, 6, 7, 8, 9, 8, 10, 11, 10, 12, 13, 12, 10, 9, 8, 9, 7, 9, 7, 6, 7, 8, 6, 4, 6, 9, 8, 10, 11, 10, 8, 9, 8, 9, 11, 12}, // 古典
			{9, 10, 9, 10, 13, 12, 11, 9, 10, 8, 6, 7, 6, 7, 6, 7, 6, 7, 8, 9, 8, 6, 7, 6, 8, 9, 8, 10, 12, 10, 11, 13, 11, 9, 7, 5}, // 摇滚
			{4, 5, 6, 8, 7, 8, 9, 12, 10, 8, 9, 8, 7, 7, 8, 7, 6, 7, 8, 9, 9, 10, 11, 10, 10, 9, 10, 9, 10, 9, 10, 8, 6, 7, 5, 7}, // 新闻
			{6, 7, 6, 8, 9, 8, 9, 7, 9, 11, 13, 11, 9, 7, 9, 10, 9, 10, 9, 11, 13, 11, 10, 11, 8, 7, 8, 10, 9, 10, 9, 8, 9, 8, 7, 8}, // 城市
			{5, 7, 5, 8, 9, 8, 10, 12, 10, 9, 8, 9, 8, 10, 11, 12, 11, 10, 8, 9, 8, 6, 7, 6, 7, 10, 11, 12, 13, 12, 9, 7, 9, 7, 4, 3} // 电子
	};
	public static final String[] eqTitles_36 = {"32hz", "50hz", "80hz", "150hz", "200hz", "250hz", "300hz", "400hz", "500hz", "700hz", "800hz", "900hz",
			"1.0k", "1.2k", "1.5k", "1.75k", "2.0k", "2.5k", "2.8k", "3.2k", "4.0k", "5.0k", "6.4k", "7.5k",
			"8.0k", "9.0k", "10k", "10.5k", "11k", "11.5k", "12.5k", "13k", "13.5k", "14k", "14.5k", "15k"
	};
//	public static final String[] eqTitles_36 = {"32hz", "50hz", "80hz", "150hz", "200hz", "250hz", "300hz", "400hz", "500hz", "700hz", "800hz", "900hz",
//			"1.0khz", "1.2khz", "1.5khz", "1.75khz", "2.0khz", "2.5khz", "2.8khz", "3.2khz", "4.0khz", "5.0khz", "6.4khz", "7.5khz",
//			"8.0khz", "9.0khz", "10khz", "10.5khz", "11khz", "11.5khz", "12.5khz", "13khz", "13.5khz", "14khz", "14.5khz", "15khz"
//	};
	public static final String[] eqTitles_12 = {"60HZ", "80HZ", "100HZ", "120HZ", "500HZ", "1KHZ", "1.5KHZ", "2KHZ", "7.5KHZ", "10KHZ", "12.5KHZ", "15KHZ"
	};
//	public static final String[] eqTitles_12 = {"60HZ", "80HZ", "100HZ", "120HZ", "500HZ", "1KHZ", "1.5KHZ", "2KHZ", "7.5KHZ", "10KHZ", "12.5KHZ", "15KHZ"
//	};
	public static final String[] eqTitles_pt2313 = {"60HZ", "80HZ", "100HZ", "120HZ", "500HZ", "1KHZ", "1.5KHZ", "2KHZ", "7.5KHZ", "10KHZ", "12.5KHZ", "15KHZ"
	};

	public static final String[] eqTitles_48 = {
			"20", "30", "40", "50", "60", "70", "80", "95", "110", "125", "150", "175","200", "235", "275", "315",
			"375", "435", "500", "600", "700", "800", "860", "920", "1K", "1.1K", "1.2K", "1.3K","1.5K", "1.7K", "2K", "2.4K",
			"2.8K", "3.2K", "3.8K", "4.4K", "5K", "6K", "7K", "8K", "9.5K", "11K", "12.5K", "14K","15K", "16K", "17K", "18K",
	};
	public static final int[] eqTitles_48_hz = {
			20, 30, 40, 50, 60, 70, 80, 95, 110, 125, 150, 175,200, 235, 275, 315,
			375, 435, 500, 600, 700, 800, 860, 920, 1000, 1100, 1200, 1300,1500, 1700, 2000, 2400,
			2800, 3200, 3800, 4400, 5000, 6000, 7000, 8000, 9500, 11000, 12500, 14000,15000, 16000, 17000, 18000,
	};


	public static String bytesToHexString(byte[] bArr) {
		StringBuffer sb = new StringBuffer(bArr.length);
		String sTmp;

		for (int i = 0; i < bArr.length; i++) {
			sTmp = Integer.toHexString(0xFF & bArr[i]);
			if (sTmp.length() < 2){
				sb.append(0);
			}
			sb.append(sTmp.toUpperCase());
		}
		return sb.toString();
	}
	/**
	 * hex字符串转byte数组
	 * @param inHex 待转换的Hex字符串
	 * @return  转换后的byte数组结果
	 */
	public static byte[] hexToByteArray(String inHex){
		int hexlen = inHex.length();
		byte[] result;
		if (hexlen % 2 == 1){
			//奇数
			hexlen++;
			result = new byte[(hexlen/2)];
			inHex="0"+inHex;
		}else {
			//偶数
			result = new byte[(hexlen/2)];
		}
		int j=0;
		for (int i = 0; i < hexlen; i+=2){
			result[j]=(byte)Integer.parseInt(inHex.substring(i,i+2),16);
			j++;
		}
		return result;
	}
}
