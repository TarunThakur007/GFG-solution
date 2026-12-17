l = greater;
                }
            }
            if(nums[i][nums.length - i - 1] > val){
                greater = nums[i][nums.length - i - 1];
                boolean prime = true;

                for(int j = 2; j*j <= greater; j++){
                   if(greater%j == 0){
                    prime = false;
                    break;
                }
            }
            if(prime && greater > 1){
                val = greater;
            }
        }
    }
    return val;
    }
}