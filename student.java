class Student {
    String name;
    int nim;
    int utsScore;
    int uasScore;
    int findMaxUTS(int[] utsScores, int left, int right) {
    // Base case: only one element
    if (left == right) {
        return utsScores[left];
    }
    
    // Divide
    int mid = (left + right) / 2;
    
    // Conquer
    int leftMax = findMaxUTS(utsScores, left, mid);
    int rightMax = findMaxUTS(utsScores, mid + 1, right);
    
    // Combine
    return (leftMax > rightMax) ? leftMax : rightMax;
}
int findMinUTS(int[] utsScores, int left, int right) {
    // Base case: only one element
    if (left == right) {
        return utsScores[left];
    }
    
    // Divide
    int mid = (left + right) / 2;
    
    // Conquer
    int leftMin = findMinUTS(utsScores, left, mid);
    int rightMin = findMinUTS(utsScores, mid + 1, right);
    
    // Combine
    return (leftMin < rightMin) ? leftMin : rightMin;
}
double averageUAS(int[] uasScores) {
    int total = 0;
    
    // Brute force: iterate through all elements
    for (int i = 0; i < uasScores.length; i++) {
        total = total + uasScores[i];
    }
    
    return (double) total / uasScores.length;
}
}