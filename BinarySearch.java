class Solution{
  public static int Search(int arr[],int target){
    int l=0;
    int h=arr.length-1;
    while(l<=h){
      int mid = (l+h)/2;
      if(arr[mid]==target) return mid;
      else if (arr[mid]>target) high= mid-1;
      else low=mid+1;
    }
    return -1;
  }
}
