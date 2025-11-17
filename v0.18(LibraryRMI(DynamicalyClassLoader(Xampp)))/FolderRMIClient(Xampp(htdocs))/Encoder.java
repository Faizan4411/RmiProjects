

/**
 *
 * @author Faizan Huusain
 */
public class Encoder {
    
    public static String shiftEncode(String shift){
    
        switch(shift){
        
            case "MORNING": return "M";
            case "EVENING": return "E";
            case "NOON"   : return "N";
           
        }
         return shift;
    }
    
    public static String groupEncode(String group){
    
        switch(group){
        
            case "MEDICAL"    : return "M";
            case "ENGINEERING": return "E";
            case "COMMERCE"   : return "C";
            case "GENERAL"    : return "G";
            
            
        }
        return group;
    
    }
   
    
}
