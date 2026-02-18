/**
 *
 *
 * IoT_Manager
 * com.gcp.iot.web.common
 * StringUtil.java
 *
 * @author bhsong
 * @version 1.0
 * @since 2024. 8. 1.
 */
package com.gcp.iot.web.cc;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.StringTokenizer;

public final class StringUtil {

    private StringUtil() {}
    /**
     * 해당 문자열이 빈 문자열인지 확인한다.
     * @param str 확인할 문자열
     * @return boolean : 빈 문자열 여부
     */
    public static boolean isEmpty(String str) {
        return str == null || str.length() == 0;
    }

    /**
     * 문자열에서 지정된 문자를 삭제한다.
     * @param str 확인할 문자열
     * @param removeChar 삭제할 문자
     * @return String : 지정된 문자를 삭제한 문자열
     */
    public static String remove(String str, char removeChar) {
        if (!isEmpty(str) && str.indexOf(removeChar) != -1) {
            char[] charArr = str.toCharArray();
            int pos = 0;

            for (int i = 0; i < charArr.length; i++) {
                if (charArr[i] != removeChar) {
                    charArr[pos++] = charArr[i];
                }
            }

            return new String(charArr, 0, pos);
        } else {
            return str;
        }
    }

    /**
     * 문자열에서 ',' 문자를 삭제한다.
     * @param str 확인할 문자열
     * @return String : ',' 문자를 삭제한 문자열
     */
    public static String removeCommaChar(String str) {
        return remove(str, ',');
    }

    /**
     * 문자열에서 '-' 문자를 삭제한다.
     * @param str 확인할 문자열
     * @return String : '-' 문자를 삭제한 문자열
     */
    public static String removeMinusChar(String str) {
        return remove(str, '-');
    }

    // TODO: 변경 필요 (convert와 같이) - 날짜, 전화번호, 주민등록번호 등 (마스킹 포함)
    /**
     * 문자열을 date 형식의 문자열로 변경한다.
     * @param date date 형식으로 변경할 문자열
     * @return String : date 형식으로 변경한 문자열
     */
    public static String addMinusChar(String date) {
        return date.length() == 8 ? date.substring(0, 4).concat("-").concat(date.substring(4, 6)).concat("-").concat(date.substring(6, 8)) : "";
    }

    /**
     * 기존 toLowerCase 메서드에서 null을 허용한 메서드
     * @param str 확인할 문자열
     * @return String : 소문자로 변환한 문자열
     */
    public static String lowerCase(String str) {
        return str == null ? null : str.toLowerCase();
    }

    /**
     * 기존 toUpperCase 메서드에서 null을 허용한 메서드
     * @param str 확인할 문자열
     * @return String : 대문자로 변환한 문자열
     */
    public static String upperCase(String str) {
        return str == null ? null : str.toUpperCase();
    }

    /**
     * 문자열이 빈 문자열인 경우 기본 문자열로 대체한다.
     * @param text 확인할 문자열
     * @param defaultStr 기본 문자열
     * @return String : 결과 문자열
     */
    public static String nvl(String text, String defaultStr) {
        String returnStr = "";
        if (text == null || "".equals(text.trim()) || "null".equals(text.toLowerCase())) {
            returnStr = isEmpty(defaultStr) ? "" : defaultStr;
        } else {
            returnStr = text;
        }

        return returnStr;
    }

    /**
     * 문자열이 빈 문자열인 경우 기본 문자열로 대체한다.
     * @param text 확인할 문자열
     * @return String : 결과 문자열
     */
    public static String nvl(String text) {
        return nvl(text, "");
    }

    /**
     * 객체가 빈 객체인 경우 기본 문자열로 대체한다.
     * @param text 확인할 객체
     * @param defaultStr 기본 문자열
     * @return String : 결과 문자열
     */
    public static String nvl(Object text, String defaultStr) {
        String returnStr = "";
        if (text == null || String.valueOf(text).toLowerCase().trim().equals("null")) {
            returnStr = defaultStr;
        } else {
            returnStr = "".equals(String.valueOf(text)) ? (isEmpty(defaultStr) ? "" : defaultStr) : String.valueOf(text);
        }

        return returnStr;
    }

    /**
     * 객체가 빈 객체인 경우 기본 문자열로 대체한다.
     * @param text 확인할 객체
     * @return String : 결과 문자열
     */
    public static String nvl(Object text) {
        return nvl(text, "");
    }

    /**
     * 파일 이름(파일 경로)의 확장자를 반환한다.
     * @param fileName 파일 이름(파일 경로)
     * @return String : 확장자
     */
    public static String getFileExt(String fileName) {
        String ext = "";
        if (!isEmpty(fileName)) {
            int index = fileName.lastIndexOf(".");
            if (index != -1) {
                ext = fileName.substring(index + 1);
            }
        }

        return ext;
    }

    /**
     * 문자열을 카멜케이스로 반환한다.
     * @param str 카멜케이스로 변환할 문자열
     * @param delim 구분자 (기본구분자 : "_")
     * @return String : 카멜케이스로 변환된 문자열
     */
    public static String toCamelCase(String str, String delim) {
        StringBuilder result = new StringBuilder();
        if (!"".equals(nvl(str))) {
            StringTokenizer st = new StringTokenizer(str, nvl(delim, "_"));
            int length = st.countTokens();
            for (int i = 0; i < length; i++) {
                String tempStr = st.nextToken();
                if (!"".equals(nvl(tempStr))) {
                    result.append(i == 0 ? lowerCase(tempStr) : tempStr.substring(0, 1).toUpperCase() + tempStr.substring(1).toLowerCase());
                }
            }
            return result.toString();
        } else {
            return str;
        }
    }

    /**
     * 날짜를 형식에 맞게 문자열로 변환한다.
     * @param date 문자열로 변환할 날짜
     * @param dateFormat 문자열로 변환할 형식
     * @return String : 형식에 맞게 변환된 문자열
     */
    public static String getTimeToStringFormat(Date date, SimpleDateFormat dateFormat) {
        return dateFormat.format(date);
    }

    /**
     * 현재 날짜를 형식에 맞게 문자열로 변환한다.
     * @param dateFormat 문자열로 변환할 형식
     * @return String : 형식에 맞게 변환된 문자열
     */
    public static String getTimeToStringFormat(SimpleDateFormat dateFormat) {
        return getTimeToStringFormat(new Date(), dateFormat);
    }

    /**
     * 현재 날짜를 Platform et 형식에 맞게 문자열로 변환한다.
     * @param date 문자열로 변환할 날짜
     * @return String : 형식에 맞게 변환된 문자열
     */
    public static String getTimeToStringFormatAtPlf(Date date) {
        return getTimeToStringFormat(date, new SimpleDateFormat("yyyyMMdd'T'HHmmss"));
    }

    /**
     * 현재 날짜를 Platform et 형식에 맞게 문자열로 변환한다.
     * @return String : 형식에 맞게 변환된 문자열
     */
    public static String getTimeToStringFormatAtPlf() {
        return getTimeToStringFormat(new SimpleDateFormat("yyyyMMdd'T'HHmmss"));
    }

    public static String getTimeMillisToStringFormatAtPlf() {
        return getTimeToStringFormat(new SimpleDateFormat("yyyyMMddHHmmssSSS"));
    }

    /**
     * 일 수를 더한 현재 날짜를 Platform et 형식에 맞게 문자열로 변환한다.
     * @param date 문자열로 변환할 날짜
     * @param days 날짜 문자열에 더할 일 수
     * @return String : 형식에 맞게 변환된 문자열
     */
    public static String getPlusDaysTimeToStringFormatAtPlf(Date date, int days) {
        Calendar cal = Calendar.getInstance();
        cal.setTime(date);
        cal.add(Calendar.DATE, days);
        Date targetDate = cal.getTime();

        return getTimeToStringFormatAtPlf(targetDate);
    }

    /**
     * 입력받은 문자열이 날짜형식으로 변환이 가능한지 확인한다.
     * @param dateStr    날짜형식 변환 가능여부 확인 대상
     * @param dateFormatStr 비교할 날짜 형식
     * @return boolean
     */
    public static boolean isDateFormat(String dateStr, String dateFormatStr) {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat(dateFormatStr);
            sdf.setLenient(false);

            sdf.parse(dateStr);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

}
