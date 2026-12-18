class Solution {
    public int calPoints(String[] operations) {
        Stack<Integer> record = new Stack<>(); 
        int sum = 0; 
        for (int i = 0; i < operations.length; i++) {
            if (operations[i].equals("+")) {
                int x = record.pop(); 
                int y = record.pop(); 
                record.push(y);
                record.push(x); 
                record.push(x+y); 
                sum += record.peek(); 
            }
            else if (operations[i].equals("C")) {
                sum -= record.pop(); 

            }
            else if (operations[i].equals("D")) {
                record.push(record.peek() * 2); 
                sum += record.peek(); 
            }
            else {
                record.push(Integer.parseInt(operations[i])); 
                sum += record.peek(); 
            }

        }
        return sum; 
    }
}