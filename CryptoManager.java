/*
 * Class: CMSC203 CRN 31775
 * Instructor: Ashique Tanveer
 * Description: Using loops and arrays to create cryptography that perform encryption and decryption on user input. 
 * Due: 03/10/26
 * Platform/compiler: Eclipse
 * I pledge that I have completed the programming  assignment independently. 
*  I have not copied the code from a student or any source. 
*  I have not given my code to any student.
*  Print your Name here: Zih-Yun Wei
*/

public class CryptoManager { 

    private static final char LOWER_RANGE = ' ';
    private static final char UPPER_RANGE = '_';
    private static final int RANGE = UPPER_RANGE - LOWER_RANGE + 1;
    // Use 64-character matrix (8X8) for Playfair cipher  
    private static final String ALPHABET64 = " ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789!\"#$%&'()*+,-./:;<=>?@[\\]^_";
    public static boolean isStringInBounds(String plainText) {
        for (int i = 0; i < plainText.length(); i++) {
            if (!(plainText.charAt(i) >= LOWER_RANGE && plainText.charAt(i) <= UPPER_RANGE)) {
                return false;
            }
        }
        return true;
    }

	/**
	 * Vigenere Cipher is a method of encrypting alphabetic text 
	 * based on the letters of a keyword. It works as below:
	 * 		Choose a keyword (e.g., KEY).
	 * 		Repeat the keyword to match the length of the plaintext.
	 * 		Each letter in the plaintext is shifted by the position of the 
	 * 		corresponding letter in the keyword (A = 0, B = 1, ..., Z = 25).
	 */   

    public static String vigenereEncryption(String plainText, String key) {
        String keyString = key; 
        //the actual key letter we're using to shift each plainText member. 
        char letter; 
        //the letters that will make up encryptedText
        int textDifference = plainText.length() - key.length();
     	String encryptedText = ""; 
        
        //seeing if we need to repeat keyword. 
        if(key.length() < plainText.length()) {
       	 for(int i = 0; i < textDifference; i++)
       	 {
       		 keyString += key.charAt(i % key.length());
       	 }
        }
        
       int keyPosition;
       int plainTextPosition;
       int encryptedPosition;
       
       for(int i = 0; i < plainText.length(); i++)
       {
           plainTextPosition = ALPHABET64.indexOf(plainText.charAt(i)); 
           keyPosition = ALPHABET64.indexOf(keyString.charAt(i)); 
           
           encryptedPosition = (plainTextPosition + keyPosition) % ALPHABET64.length();
           
           letter = ALPHABET64.charAt(encryptedPosition); 
           encryptedText += letter; 
       }
    	
    	return encryptedText; 
    }
       
   
    

   // Vigenere Decryption
   public static String vigenereDecryption(String encryptedText, String key) {
        String keyString = key; 
        //the actual key letter we're using to shift each plainText member. 
        char letter; 
        //the letters that will make up encryptedText
        int textDifference = encryptedText.length() - key.length();
     	String decryptedText = ""; 
        
        //seeing if we need to repeat keyword. 
        if(key.length() < encryptedText.length()) {
       	 for(int i = 0; i < textDifference; i++)
       	 {
       		 keyString += key.charAt(i % key.length());
       	 }
        }
        
       int keyPosition;
       int encryptedTextPosition;
       int decryptedPosition;
       
       for(int i = 0; i < encryptedText.length(); i++)
       {
           encryptedTextPosition = ALPHABET64.indexOf(encryptedText.charAt(i)); 
           keyPosition = ALPHABET64.indexOf(keyString.charAt(i)); 
           
           decryptedPosition = (encryptedTextPosition - keyPosition + ALPHABET64.length()) % ALPHABET64.length();
           
           letter = ALPHABET64.charAt(decryptedPosition); 
           decryptedText += letter; 
       }
    	
    	return decryptedText; 
    }


	/**
	 * Playfair Cipher encrypts two letters at a time instead of just one.
	 * It works as follows:
	 * A matrix (8X8 in our case) is built using a keyword
	 * Plaintext is split into letter pairs (e.g., ME ET YO UR).
	 * Encryption rules depend on the positions of the letters in the matrix:
	 *     Same row: replace each letter with the one to its right.
	 *     Same column: replace each with the one below.
	 *     Rectangle: replace each letter with the one in its own row but in the column of the other letter in the pair.
	 */    

   public static String playfairEncryption(String plainText, String key) {
       String tempString = ""; //Needed later for building an array: First create a string to hold letters.
       int matrixSize = 8;
       char matrix[][] = new char[matrixSize][matrixSize]; //tempString goes to matrix later. 
       //Variables needed 
       
       //I am first going to use if to check whether the plainText entered by the user is even or odd. 
       if( (plainText.length() % 2) != 0){
           plainText += "X";
       }
       
       /*Building an array. 
       1. I'm going to first process (STRING key) first because it has to be at the beginning 
       of the array. We need a loop so that we can use .charAt(i) and loop until key.length()
       2. IF charAt(i) is not found in (STRING tempString) then we will add the charAt(i) to tempString
       */
       
       for(int i = 0; i < key.length(); i++)
       {
           if(tempString.indexOf(key.charAt(i)) == -1)
           {
               tempString += key.charAt(i); 
           }
       }
       
       /*
       ALPHABET64
       1. Then, process (STRING ALPHABET64) second because it comes after the key and is dependent
       on letters from key. We also need to loop until we finish processing all alphabets.
       2. IF charAt(i) is not found in (STRING tempString) then we will add charAt(i) to tempString. 
       */
       
       for(int i = 0; i < ALPHABET64.length(); i++)
       {
           if(tempString.indexOf(ALPHABET64.charAt(i)) == -1)
           {
               tempString += ALPHABET64.charAt(i); 
           }
       }
       
       /*
       Turning String into a 2D array
       1. Each letter has been processed into a long String of 64 letters. Now create a usual 2d array
       loop and use charAt(i) to assign to each array. Need to increase i every column.
       array index equal to 0; 
       for every row 
           for every column
               array[row][col] = tempString.charAt(i); 
               increment array index
       */
       int index = 0; 
       for(int row = 0; row < matrixSize; row++)
       {
           for(int col = 0; col < matrixSize; col++)
           {
               matrix[row][col] = tempString.charAt(index); 
               index++; 
           }
       }
       
       /* Playfair Encryption stage
       Need to find where the plainText characters are in the matrix.
       1. Since we need to process pairs, we need to use loop to refresh pair1 & pair2.
           Need to increment by 2 and store each letter in a pair in a variable.
           
       2. Search through each array[row][col] and see if there are any matches to 
       the plainText.charAt(i). Can do this for both pairs in the same loop. 
       3. If there are matches, store the positions somewhere in a variable.
           for every row 
               for every column 
                   if plainText at character 1st pair == array[row][col]
                       rowpair1 = row;
                       colpair1 = col;
                   if plainText at character 2nd pair == array[row][col]
                       rowpair2 = row; 
                       colpair2 = col;
                       
           compare every case:
           if rowpair1 == rowpair2 
               shift right
           else if colpair1 == colpair2
               shift down 
           else 
               exchange diagonally 
       */ 
       
       String encryptedText = "";
         
         for (int i = 0; i < plainText.length(); i += 2) {

        	    char letter1 = plainText.charAt(i);
        	    char letter2 = plainText.charAt(i+1);
        	    
        	    int row1 = -1, row2 = -1, col1 = -1, col2 = -1; 
        	    
        	    for (int row = 0; row < matrixSize; row++) 
        	    {
        	    	for (int col = 0; col < matrixSize; col++) 
        	    	{
        	    		if (matrix[row][col] == letter1) 
        	    		{
        	                row1 = row;
        	                col1 = col;
        	            }

        	            if (matrix[row][col] == letter2) 
        	            {
        	                row2 = row;
        	                col2 = col;
        	            }
        	            
        	    	}

        	    }
        	    if(row1 == row2)
        	    {
        	    	encryptedText += "" + matrix[row1][(col1 + 1) % matrixSize] + matrix[row2][(col2 + 1) % matrixSize]; 
        	    }
        	    else if(col1 == col2)
        	    {
        	    	encryptedText += "" + matrix[(row1 + 1) % matrixSize][col1] + matrix[(row2 + 1)% matrixSize][col2];
        	    }
        	    else
        	    {
        	    	encryptedText += "" + matrix[row1][col2] + matrix[row2][col1];
        	    }
        	 
        	 
         }
         return encryptedText; 
          
    }
    
    
    public static String playfairDecryption(String encryptedText, String key) {
        String tempString = ""; //Needed later for building an array: First create a string to hold letters.
        int matrixSize = 8;
        char matrix[][] = new char[matrixSize][matrixSize]; //tempString goes to matrix later. 
        //Variables needed 
        
        //I am first going to use if to check whether the plainText entered by the user is even or odd. 
        if( (encryptedText.length() % 2) != 0){
            encryptedText += "X";
        }
        
        /*B uilding an array. 
        1. I'm going to first process (STRING key) first because it has to be at the beginning 
        of the array. We need a loop so that we can use .charAt(i) and loop until key.length()
        2. IF charAt(i) is not found in (STRING tempString) then we will add the charAt(i) to tempString
        */
        
        for(int i = 0; i < key.length(); i++)
        {
            if(tempString.indexOf(key.charAt(i)) == -1)
            {
                tempString += key.charAt(i); 
            }
        }
        
        /*
        ALPHABET64
        1. Then, process (STRING ALPHABET64) second because it comes after the key and is dependent
        on letters from key. We also need to loop until we finish processing all alphabets.
        2. IF charAt(i) is not found in (STRING tempString) then we will add charAt(i) to tempString. 
        */
        
        for(int i = 0; i < ALPHABET64.length(); i++)
        {
            if(tempString.indexOf(ALPHABET64.charAt(i)) == -1)
            {
                tempString += ALPHABET64.charAt(i); 
            }
        }
        
        /*
        Turning String into a 2D array
        1. Each letter has been processed into a long String of 64 letters. Now create a usual 2d array
        loop and use charAt(i) to assign to each array. Need to increase i every column.
        array index equal to 0; 
        for every row 
            for every column
                array[row][col] = tempString.charAt(i); 
                increment array index
        */
        int index = 0; 
        for(int row = 0; row < matrixSize; row++)
        {
            for(int col = 0; col < matrixSize; col++)
            {
                matrix[row][col] = tempString.charAt(index); 
                index++; 
            }
        }
        
        /* Playfair Encryption stage
        Need to find where the plainText characters are in the matrix.
        1. Since we need to process pairs, we need to use loop to refresh pair1 & pair2.
            Need to increment by 2 and store each letter in a pair in a variable.
            
        2. Search through each array[row][col] and see if there are any matches to 
        the plainText.charAt(i). Can do this for both pairs in the same loop. 
        3. If there are matches, store the positions somewhere in a variable.
            for every row 
                for every column 
                    if plainText at character 1st pair == array[row][col]
                        rowpair1 = row;
                        colpair1 = col;
                    if plainText at character 2nd pair == array[row][col]
                        rowpair2 = row; 
                        colpair2 = col;
                        
            compare every case:
            if rowpair1 == rowpair2 
                shift right
            else if colpair1 == colpair2
                shift down 
            else 
                exchange diagonally 
                
            At the end throw out the X that may have resulted from odd plainTexts.
        */ 
        
         String decryptedText = ""; 
         
         for (int i = 0; i < encryptedText.length(); i += 2) {

        	    char letter1 = encryptedText.charAt(i);
        	    char letter2 = encryptedText.charAt(i+1);
        	    
        	    int row1 = -1, row2 = -1, col1 = -1, col2 = -1; 
        	    
        	    for (int row = 0; row < matrixSize; row++) 
        	    {
        	    	for (int col = 0; col < matrixSize; col++) 
        	    	{
        	    		if (matrix[row][col] == letter1) 
        	    		{
        	                row1 = row;
        	                col1 = col;
        	            }

        	            if (matrix[row][col] == letter2) 
        	            {
        	                row2 = row;
        	                col2 = col;
        	            }
        	            
        	    	}

        	    }
        	    if(row1 == row2)
        	    {
        	    	decryptedText += "" + matrix[row1][(col1 - 1 + matrixSize) % matrixSize] + matrix[row2][(col2 - 1 + matrixSize) % matrixSize]; 
        	    }
        	    else if(col1 == col2)
        	    {
        	    	decryptedText += "" + matrix[(row1 - 1 + matrixSize) % matrixSize][col1] + matrix[(row2 - 1 + matrixSize)% matrixSize][col2];
        	    }
        	    else
        	    {
        	    	decryptedText += "" + matrix[row1][col2] + matrix[row2][col1];
        	    }
        	 
        	 
         }
         if (decryptedText.endsWith("X")) {
        	    decryptedText = decryptedText.substring(0, decryptedText.length() - 1);
        	}
         return decryptedText; 
         
    }

    /**
     * Caesar Cipher is a simple substitution cipher that replaces each letter in a message 
     * with a letter some fixed number of positions down the alphabet. 
     * For example, with a shift of 3, 'A' would become 'D', 'B' would become 'E', and so on.
     */    
 
    public static String caesarEncryption(String plainText, int key) {
    	char letter; 
    	String encryptedText = ""; 
		key = key % RANGE; 
    	for(int i = 0; i < plainText.length(); i++)
    	{
    		letter = plainText.charAt(i); 
    		letter += key; 
    		if(letter > UPPER_RANGE) {
    		letter = (char)(( letter % UPPER_RANGE) + LOWER_RANGE -1); 
    			
    		}
    	
    		encryptedText += letter; 
    		
    	}
    	
    	return encryptedText; 
    }

    // Caesar Decryption
    public static String caesarDecryption(String encryptedText, int key) {
    	char letter; 
    	String decryptedText = ""; 
		key = key % RANGE; 
    	for(int i = 0; i < encryptedText.length(); i++)
    	{
    		letter = encryptedText.charAt(i); 
    		letter -= key; 
    		
    		if(letter < LOWER_RANGE) {
    		letter = (char)(UPPER_RANGE - (LOWER_RANGE - letter - 1));
    			
    		}
    	
    		decryptedText += letter; 
    		
    	}
    	
    	return decryptedText; 
    }
    	
}    