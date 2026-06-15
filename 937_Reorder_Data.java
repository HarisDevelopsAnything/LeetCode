class Solution {
    boolean isLetterLog(String logstr){
        String logtrim = logstr.trim();
        String logcontent = logtrim.substring(logtrim.indexOf(" ")+1);
        for(int i=0;i<logcontent.length();i++){
            if(Character.isDigit(logcontent.charAt(i))) return false;
        }
        return true;
    }
    
    boolean isLogGreater(String log1, String log2){
        String id1=log1.substring(0,log1.indexOf(" ")); 
        String id2=log2.substring(0,log2.indexOf(" "));
        String con1 = log1.substring(log1.indexOf(" ")+1);
        String con2 = log2.substring(log2.indexOf(" ")+1);
        if(con2.equals(con1)){
            if(id1.compareTo(id2) > 0) return true;
            return false; 
        }
        else{
            if(con1.compareTo(con2) > 0) return true;
            return false;
        }
    }

    public String[] reorderLogFiles(String[] logs) {
        int nlogs = logs.length;
        String letterLogs[] = new String[nlogs];
        String digitLogs[] = new String[nlogs];
        int lli = 0;
        int dli = 0;
        for(int i=0;i<nlogs;i++){
            if(isLetterLog(logs[i])){
                letterLogs[lli] = logs[i];
                lli++;
            }
            else{
                digitLogs[dli] = logs[i];
                dli++;
            }
        }
        System.out.println("Letter logs: "+lli);
        System.out.println("Digit logs: "+dli);
        for(int i=0;i<lli;i++){
            for(int j=0;j<lli-i-1;j++){
                if(isLogGreater(letterLogs[j],letterLogs[j+1])){
                    String sw = letterLogs[j];
                    letterLogs[j] = letterLogs[j+1];
                    letterLogs[j+1] = sw;
                }
            }
        }
        int li=0,di=0;
        for(int i=0;i<nlogs;i++){
            if(li<lli){
                logs[i] = letterLogs[li];
                li++;
            }
            else{
                logs[i] = digitLogs[di];
                di++;
            }
        }
        return logs;
    }
}