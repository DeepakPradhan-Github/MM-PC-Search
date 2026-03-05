package com.datacom.special;


import java.util.Vector;

import com.datacom.mmpc.validatePlans;
import com.datacom.mmpc.UserDetails;
import com.datacom.mmpc.validatePlans165;
import com.datacom.reader.Reader;

public class plan165
{
  /// private UserDetails mUserDetails; 

    private int mAge,mTerm;

    private long mPremAmt;    
    private int mDabSum;
    private long mTermRiderSA;
    private String mMode;
    private String mLARate;
    private long yprem,hprem,qprem,mprem;
    private int ylyRebate;
    private int hlyRebate;
    private double noOfUnits;
    private final validatePlans165 mappMIDlet;
    private long dabSUMY,dabSUMH,dabSUMQ,dabSUMM;
    private long TrPremY,TrPremH,TrPremQ,TrPremM,mMaturitySA;
    public String rs;
    private String mResultStr;
    long la[];
    
    /*public plan165(validatePlans validatePlans165)
    {
       mappMIDlet = validatePlans165;
    }*/

   public plan165(validatePlans165 validatePlans165) {
		// TODO Auto-generated constructor stub
	   this.mappMIDlet = validatePlans165;
	}

	/*
	* Holds MSARates in a 2D array with colums as Terms and rows Ages. To access say age 12 and term of 5 
	* use mMSARates[5][12]; 
	*/
    private int[][] mMSARates =
    {
        {
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0
        },
        {
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0
        },
        {
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0
        },
        {
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2583, 2583, 2583, 2583, 2583, 2583, 2583, 2581, 2577, 2574, 2570, 2568, 2568, 2566, 2563, 2563, 2563, 2564, 2561, 2559, 2555, 2548, 2542, 2531, 2520, 2509, 2494, 2477, 2459, 2439, 2422, 2398, 2372, 2339, 2301, 2260, 2211, 2158, 2100, 2038, 1971, 1897, 1819, 1736, 1654, 1568, 1473, 1357, 1221
        },
        {
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 3671, 3671, 3671, 3671, 3671, 3671, 3671, 3665, 3662, 3659, 3656, 3653, 3649, 3650, 3646, 3646, 3646, 3643, 3644, 3637, 3632, 3623, 3610, 3595, 3580, 3562, 3541, 3516, 3492, 3467, 3440, 3403, 3363, 3317, 3265, 3203, 3135, 3061, 2980, 2892, 2798, 2694, 2587, 2475, 2360, 2232, 2091, 1920, 1718
        },
        {
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4765, 4765, 4765, 4765, 4765, 4765, 4765, 4757, 4753, 4749, 4745, 4741, 4737, 4737, 4738, 4733, 4733, 4730, 4726, 4718, 4711, 4695, 4680, 4665, 4641, 4614, 4587, 4560, 4524, 4489, 4450, 4404, 4349, 4286, 4215, 4136, 4045, 3945, 3841, 3724, 3599, 3465, 3325, 3181, 3025, 2851, 2651, 2416, 2139
        },
        {
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 5927, 5927, 5927, 5927, 5927, 5927, 5927, 5922, 5917, 5912, 5908, 5903, 5897, 5898, 5898, 5893, 5893, 5889, 5879, 5870, 5856, 5837, 5819, 5795, 5767, 5733, 5700, 5662, 5619, 5571, 5519, 5456, 5384, 5303, 5211, 5109, 4991, 4868, 4730, 4580, 4420, 4259, 4081, 3893, 3683, 3451, 3181, 2866, 2503
        },
        {
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 7143, 7143, 7143, 7143, 7143, 7143, 7143, 7131, 7125, 7119, 7113, 7113, 7107, 7107, 7101, 7102, 7097, 7092, 7081, 7064, 7048, 7026, 6998, 6964, 6931, 6891, 6846, 6801, 6744, 6688, 6620, 6541, 6443, 6340, 6225, 6098, 5952, 5799, 5627, 5443, 5250, 5051, 4832, 4587, 4316, 4004, 3659, 3250, 2827
        },
        {
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 8411, 8411, 8411, 8411, 8411, 8411, 8411, 8397, 8390, 8391, 8384, 8377, 8377, 8370, 8371, 8364, 8359, 8346, 8334, 8315, 8289, 8264, 8225, 8186, 8148, 8095, 8042, 7984, 7919, 7840, 7755, 7657, 7544, 7410, 7269, 7106, 6936, 6744, 6536, 6319, 6093, 5837, 5558, 5256, 4907, 4517, 4068, 3595, 3037
        },
        {
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 9750, 9750, 9750, 9750, 9750, 9750, 9750, 9742, 9735, 9727, 9718, 9719, 9711, 9703, 9704, 9689, 9683, 9669, 9647, 9627, 9598, 9562, 9517, 9473, 9421, 9362, 9303, 9229, 9139, 9041, 8937, 8817, 8681, 8520, 8351, 8156, 7944, 7714, 7473, 7215, 6938, 6626, 6277, 5893, 5460, 4970, 4460, 3841, 3129
        },
        {
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 11174, 11174, 11174, 11174, 11174, 11174, 11174, 11165, 11156, 11147, 11147, 11138, 11129, 11121, 11113, 11107, 11091, 11076, 11053, 11020, 10979, 10939, 10889, 10840, 10773, 10707, 10623, 10531, 10431, 10313, 10187, 10033, 9870, 9679, 9479, 9248, 8998, 8726, 8442, 8128, 7794, 7408, 6979, 6508, 5969, 5407, 4744, 3971, 3059
        },
        {
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 12700, 12700, 12700, 12700, 12700, 12700, 12700, 12690, 12680, 12670, 12671, 12661, 12651, 12643, 12635, 12618, 12601, 12574, 12549, 12503, 12469, 12414, 12359, 12295, 12210, 12127, 12035, 11923, 11802, 11661, 11499, 11329, 11125, 10901, 10654, 10384, 10101, 9795, 9453, 9076, 8653, 8194, 7672, 7087, 6463, 5761, 4922, 3949, 0
        },
        {
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 14241, 14241, 14241, 14241, 14241, 14241, 14241, 14230, 14218, 14219, 14208, 14198, 14189, 14180, 14160, 14142, 14112, 14085, 14046, 14009, 13960, 13899, 13828, 13747, 13655, 13553, 13442, 13308, 13164, 12998, 12809, 12596, 12373, 12113, 11827, 11513, 11173, 10807, 10401, 9957, 9459, 8892, 8266, 7598, 6841, 5945, 4915, 0, 0
        },
        {
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 15894, 15894, 15894, 15894, 15894, 15894, 15894, 15895, 15883, 15871, 15859, 15849, 15826, 15818, 15797, 15779, 15748, 15705, 15664, 15610, 15544, 15480, 15390, 15303, 15191, 15068, 14935, 14777, 14608, 14414, 14194, 13948, 13675, 13375, 13043, 12697, 12308, 11875, 11384, 10847, 10249, 9571, 8860, 8051, 7103, 6004, 0, 0, 0
        },
        {
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 17699, 17699, 17699, 17699, 17699, 17699, 17699, 17685, 17672, 17659, 17648, 17622, 17614, 17591, 17571, 17537, 17490, 17460, 17401, 17344, 17274, 17191, 17080, 16973, 16854, 16708, 16551, 16365, 16152, 15927, 15673, 15390, 15076, 14728, 14365, 13936, 13477, 12969, 12395, 11752, 11037, 10287, 9409, 8394, 7230, 0, 0, 0, 0
        },
        {
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 19656, 19656, 19656, 19656, 19656, 19656, 19656, 19641, 19628, 19615, 19587, 19578, 19553, 19531, 19494, 19459, 19410, 19362, 19300, 19223, 19150, 19046, 18930, 18800, 18640, 18485, 18283, 18085, 17839, 17579, 17287, 16962, 16599, 16201, 15769, 15283, 14725, 14132, 13444, 12696, 11869, 10940, 9879, 8655, 0, 0, 0, 0, 0
        },
        {
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 21296, 21296, 21296, 21296, 21296, 21296, 21296, 21281, 21249, 21237, 21228, 21201, 21177, 21137, 21100, 21065, 21014, 20947, 20883, 20786, 20694, 20587, 20448, 20296, 20130, 19931, 19720, 19474, 19195, 18902, 18573, 18204, 17797, 17353, 16852, 16294, 15657, 14959, 14175, 13329, 12350, 11252, 9978, 0, 0, 0, 0, 0, 0
        },
        {
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 22965, 22965, 22965, 22965, 22965, 22965, 22965, 22951, 22918, 22908, 22879, 22853, 22810, 22770, 22733, 22678, 22626, 22558, 22475, 22376, 22262, 22134, 21971, 21794, 21602, 21376, 21135, 20858, 20544, 20214, 19841, 19428, 18975, 18462, 17888, 17251, 16527, 15711, 14852, 13851, 12723, 11406, 0, 0, 0, 0, 0, 0, 0
        },
        {
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 24662, 24662, 24662, 24662, 24662, 24662, 24662, 24627, 24616, 24585, 24557, 24511, 24490, 24428, 24392, 24336, 24264, 24174, 24091, 23970, 23833, 23682, 23515, 23311, 23093, 22836, 22564, 22252, 21901, 21527, 21111, 20653, 20130, 19543, 18889, 18167, 17322, 16431, 15415, 14264, 12912, 0, 0, 0, 0, 0, 0, 0, 0
        },
        {
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 26361, 26361, 26361, 26361, 26361, 26361, 26361, 26349, 26317, 26287, 26237, 26215, 26173, 26110, 26051, 25997, 25902, 25813, 25708, 25587, 25426, 25249, 25056, 24824, 24576, 24311, 23980, 23632, 23260, 22844, 22358, 21855, 21257, 20590, 19850, 19006, 18088, 17064, 15870, 14519, 0, 0, 0, 0, 0, 0, 0, 0, 0
        },
        {
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 28106, 28106, 28106, 28106, 28106, 28106, 28106, 28071, 28039, 28012, 27963, 27918, 27876, 27814, 27731, 27655, 27586, 27474, 27345, 27200, 27012, 26834, 26614, 26351, 26071, 25747, 25405, 25012, 24598, 24111, 23606, 23001, 22351, 21596, 20733, 19819, 18765, 17562, 16164, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0
        },
        {
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 29845, 29845, 29845, 29845, 29845, 29845, 29845, 29812, 29783, 29731, 29683, 29639, 29572, 29511, 29430, 29357, 29238, 29129, 28975, 28804, 28615, 28410, 28160, 27864, 27550, 27188, 26801, 26393, 25908, 25376, 24796, 24140, 23374, 22524, 21592, 20512, 19307, 17930, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0
        },
        {
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 31601, 31601, 31601, 31601, 31601, 31601, 31601, 31571, 31544, 31493, 31446, 31375, 31311, 31225, 31147, 31050, 30935, 30772, 30620, 30420, 30204, 29969, 29686, 29385, 29034, 28627, 28197, 27748, 27218, 26609, 25950, 25207, 24346, 23398, 22329, 21129, 19717, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0
        },
        {
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 33402, 33402, 33402, 33402, 33402, 33402, 33402, 33344, 33290, 33240, 33196, 33127, 33036, 32954, 32851, 32729, 32587, 32426, 32247, 32049, 31802, 31536, 31219, 30881, 30485, 30066, 29593, 29070, 28463, 27804, 27058, 26188, 25263, 24212, 22991, 21584, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0
        },
        {
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 35155, 35155, 35155, 35155, 35155, 35155, 35155, 35129, 35045, 34997, 34925, 34861, 34774, 34665, 34568, 34418, 34281, 34092, 33883, 33656, 33376, 33075, 32721, 32338, 31932, 31471, 30922, 30355, 29664, 28919, 28078, 27184, 26122, 24920, 23527, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0
        },
        {
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 36945, 36945, 36945, 36945, 36945, 36945, 36945, 36889, 36839, 36763, 36695, 36603, 36488, 36385, 36261, 36116, 35917, 35732, 35492, 35233, 34952, 34615, 34214, 33824, 33342, 32839, 32246, 31597, 30854, 30014, 29079, 28048, 26873, 25501, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0
        },
        {
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 38741, 38741, 38741, 38741, 38741, 38741, 38741, 38653, 38607, 38500, 38439, 38317, 38208, 38077, 37960, 37786, 37591, 37375, 37103, 36808, 36492, 36109, 35701, 35233, 34746, 34164, 33525, 32788, 31951, 31057, 30023, 28841, 27497, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0
        },
        {
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 40503, 40503, 40503, 40503, 40503, 40503, 40503, 40418, 40342, 40277, 40186, 40071, 39933, 39771, 39625, 39420, 39231, 38983, 38674, 38381, 38019, 37632, 37143, 36674, 36066, 35439, 34712, 33922, 33033, 31999, 30856, 29504, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0
        },
        {
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 42263, 42263, 42263, 42263, 42263, 42263, 42263, 42183, 42114, 42018, 41897, 41751, 41620, 41466, 41289, 41091, 40830, 40546, 40238, 39900, 39495, 39067, 38577, 38027, 37374, 36658, 35878, 34998, 34012, 32870, 31559, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0
        },
        {
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 44020, 44020, 44020, 44020, 44020, 44020, 44020, 43947, 43846, 43718, 43605, 43466, 43304, 43118, 42909, 42676, 42419, 42139, 41786, 41405, 41001, 40490, 39960, 39324, 38623, 37857, 36988, 36011, 34873, 33609, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0
        },
        {
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 45772, 45772, 45772, 45772, 45772, 45772, 45772, 45665, 45530, 45411, 45307, 45136, 44940, 44763, 44518, 44292, 43998, 43672, 43319, 42898, 42410, 41857, 41286, 40604, 39807, 38952, 38034, 36903, 35694, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0
        },
        {
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 47472, 47472, 47472, 47472, 47472, 47472, 47472, 47375, 47248, 47095, 46959, 46797, 46565, 46353, 46115, 45852, 45511, 45187, 44747, 44332, 43803, 43209, 42547, 41768, 40979, 40028, 38957, 37758, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0
        },
        {
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 49161, 49161, 49161, 49161, 49161, 49161, 49161, 49028, 48912, 48768, 48598, 48400, 48177, 47927, 47651, 47340, 47002, 46638, 46204, 45702, 45132, 44494, 43735, 42917, 42034, 40978, 39791, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0
        },
        {
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 50836, 50836, 50836, 50836, 50836, 50836, 50836, 50666, 50514, 50382, 50174, 49987, 49724, 49482, 49157, 48852, 48471, 48069, 47545, 47003, 46390, 45705, 44910, 43996, 43011, 41839, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0
        },
        {
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 52446, 52446, 52446, 52446, 52446, 52446, 52446, 52286, 52145, 51927, 51729, 51503, 51248, 50959, 50638, 50291, 49870, 49429, 48864, 48279, 47621, 46851, 45959, 44995, 43841, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0
        },
        {
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 54035, 54035, 54035, 54035, 54035, 54035, 54035, 53886, 53707, 53499, 53261, 52993, 52741, 52405, 52095, 51655, 51247, 50712, 50158, 49474, 48730, 47920, 46980, 45846, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0
        },
        {
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 55601, 55601, 55601, 55601, 55601, 55601, 55601, 55412, 55192, 54995, 54767, 54448, 54150, 53823, 53419, 52992, 52545, 51968, 51313, 50599, 49817, 48903, 47851, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0
        },
        {
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 57088, 57088, 57088, 57088, 57088, 57088, 57088, 56911, 56702, 56461, 56182, 55869, 55527, 55160, 54769, 54303, 53758, 53135, 52454, 51702, 50817, 49791, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0
        },
        {
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 58544, 58544, 58544, 58544, 58544, 58544, 58544, 58324, 58126, 57832, 57561, 57260, 56875, 56466, 56036, 55468, 54939, 54231, 53511, 52656, 51720, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0
        },
        {
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 59968, 59968, 59968, 59968, 59968, 59968, 59968, 59759, 59451, 59223, 58906, 58562, 58134, 57683, 57212, 56659, 55985, 55301, 54477, 53573, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0
        },
        {
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 61298, 61298, 61298, 61298, 61298, 61298, 61298, 61094, 60793, 60520, 60158, 59771, 59361, 58867, 58290, 57715, 57003, 56278, 55341, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0
        }
    };

   /*
	* Finds the specific maturity sum assured based on the chart with the help of inputs 
	* of age and term
	* @param age
	* @param term
	* @return MSA Rates after matching the age and term from chart.
	*/
    public int getMSARates(int age, int term)
    {
        return this.mMSARates[term][age];
    }

   /*
	* Calculate the Maturity Sum Assured 
	* @param MSARate the rate returend from getMSARates() method
	* @param userMonthlyPremium the monthly premium taken from user
	* @return MSA after calculating in double format
	*/
    public String getMaturitySumAssured(UserDetails muserDetails)
    {
         try{
     //   mUserDetails = userDetails;
          mAge=Integer.parseInt((String)muserDetails.get(UserDetails.DATE_OF_BIRTH));
          //System.out.println("mAge "+ mAge);
          mTerm=Integer.parseInt((String)muserDetails.get(UserDetails.TERM));
          //System.out.println("mTerm "+ mTerm);
//        mPremAmt=Long.parseLong((String)muserDetails.get(UserDetails.PREMIUM_AMMOUNT));
          mPremAmt=Integer.parseInt((String)muserDetails.get(UserDetails.PREMIUM_AMMOUNT));
          //System.out.println("mPremAmt "+ mPremAmt);
          mTermRiderSA=Long.parseLong((String)muserDetails.get(UserDetails.TERMRIDERSA));
          //System.out.println("mTermRiderSA "+ mTermRiderSA);
          mDabSum=Integer.parseInt((String)muserDetails.get(UserDetails.DABSUM));
          //System.out.println("mDabSum "+ mDabSum);
          mMode=(String)muserDetails.get(UserDetails.MODE);
          //System.out.println("mMode "+ mMode);
          mLARate=(String)muserDetails.get(UserDetails.LOYALITYRATE);
          //System.out.println("mLARate "+ mLARate);
//        //System.out.println("La Rate : " + mLARate);
          mResultStr=(String)muserDetails.get(UserDetails.RESULTSTRING);
         //System.out.println("mResultStr "+ mResultStr);
        }catch(Exception e){
        	e.printStackTrace();
        }

        ylyRebate=2;
        hlyRebate=1;

        noOfUnits=mPremAmt/50.0;
        la=getLArate();

        mMaturitySA=Concate((((getMSARates(mAge,mTerm))/1000.0D) *((mPremAmt / 100.0D)/1000.0D)));

        getPremiumForAll();

        displayPremium();

        return rs;
    }

   /*
	* Find which terms are applied for the given age 
	* @param age 
	* @return A string array filled with the terms 
	*/
    public static String getTerm(int age) throws NullPointerException
    {
        try
        {
            String[] term = null;
            if (age > 11) //Validate the age if not less than 12 according to the charts
            {
                if (age <= 30) //If age is below 30 then calculate the terms till 40 and fills the array
                {
                    term = new String[40 - 2];
                    for (int i = 0, j = 3; i<(40-2);i++, j++)
                    {
                        term[i] = "" + (j);
                        //// //System.out.println(i + " : " + term[i]);
                    }
                } 
                else if (age > 30) //If age is ablove 30 then keep on decresing the terms as applicable.
                {
                    int c = 40;
                    int len = (age - 30);
                    len = c - len;
                    term = new String[len-2];
                    for (int i = 0, j = 3; i<(len-2); i++, j++)
                    {
                        term[i] = "" + (j);
                        //// //System.out.println(i + " : " + term[i]);
                    }
                }
                
                String endTerm = "";
                endTerm = term[term.length-1];

                return endTerm;
            } else
            {
                throw new NullPointerException();
            }
        } catch (NullPointerException e)
        {
            throw e;
        }
    }

	/*
     * Returns the list age staring from 12 till 60
     * @return string array of age starting from 12 to 60
     */
  /*  public static String[] getAge()
    {
        String[] age = new String[49];
       
        for(int i=0, j=12 ; i<49; i++, j++)
        {
            age[i] = "" + j;
        }

        return age;
    }*/

   public String displayPremium()
    {
	   //System.out.println("printing inside plan165 of display premium "+rs);
	   
        if(mMode.equals("All"))
        {
           this.rs = mappMIDlet.getResult()+ " under JEEVAN SARAL PLAN (Plan No.-165) for SA:" +
                     Long.toString(mPremAmt*250) + " Term:"+ mTerm + " PPT:"+ mTerm + mResultStr + "\n" + "Yly- Rs." + this.yprem + "\n" + "Hly- Rs." + this.hprem + "\n" + "Qly- Rs." + this.qprem + "\n" + "Mly- Rs." + this.mprem + "\n"  ;
           //System.out.println("RS "+rs);
        }
           
        else
        {
             String modePrem=getModePremium();
           
            this.rs = mappMIDlet.getResult()+" under JEEVAN SARAL PLAN (Plan No.-165) for SA:" +
                      Long.toString(mPremAmt*250) + " Term:"+ mTerm + " PPT:"+ mTerm + mResultStr + "\n" + modePrem + "\n";
            //System.out.println("RS "+rs);
        }

        int term_end=mAge+mTerm;
        if(mLARate.equals("6%"))
        {
            this.rs= this.rs + "\nAppr. Rtns at Age "+ term_end +"\nas per 6% Scenario" + "\nMSA- " + mMaturitySA + "\nLA- " +la[0]+"\nTotal- "+(mMaturitySA+la[0]);
            
            validatePlans.isBothSelected=false;
            validatePlans.growthScenario[0]=6;
            validatePlans.growthScenario[1]=0;
            validatePlans.termEnd=term_end;
            validatePlans.bonus=mMaturitySA;
            validatePlans.fab=la[0];
            validatePlans.totalBonus=(mMaturitySA+la[0]);
        }
        else if(mLARate.equals("10%"))
        {
            this.rs= this.rs + "\nAppr. Rtns at Age "+ term_end +"\nas per 10% Scenario" + "\nMSA- " + mMaturitySA + "\nLA- " +la[0]+"\nTotal- "+(mMaturitySA+la[0]);

            validatePlans.isBothSelected=false;
            validatePlans.growthScenario[0]=0;
            validatePlans.growthScenario[1]=10;
          	validatePlans.termEnd=term_end;
          	validatePlans.bonus=mMaturitySA;
          	validatePlans.fab=la[0];
          	validatePlans.totalBonus=(mMaturitySA+la[0]);
        }
        else
        {
            this.rs= this.rs + "\nAppr. Rtns at Age "+ term_end+"\nas per 6% Scenario" + "\nMSA- " + mMaturitySA + "\nLA- " +la[0]+"\nTotal- "+(mMaturitySA+la[0])
                   +"\n\nas per 10% Scenario" + "\nMSA- " + mMaturitySA + "\nLA- " +la[1]+"\nTotal- "+(mMaturitySA+la[1]);
           
            validatePlans.isBothSelected=true;
            validatePlans.growthScenario[0]=6;
            validatePlans.growthScenario[1]=10;
            validatePlans.termEnd=term_end;
            validatePlans.bonus=mMaturitySA;
            validatePlans.fab=la[0];
            validatePlans.fab165=la[1];
            validatePlans.totalBonus=(mMaturitySA+la[0]);
            validatePlans.totalBonus165=(mMaturitySA+la[1]);
        }

        validatePlans.yrlyPremium=this.yprem;
        validatePlans.halfYrlyPremium=this.hprem;
        validatePlans.quaterlyPermium=this.qprem;
        validatePlans.monthlyPremium=this.mprem;
        
        return rs;
   }

    private void getPremiumForAll()
    {
        if(mMode.equals("All"))
         {
             this.yprem=Concate(((mPremAmt/1000.0D)*0.012)-(((mPremAmt/1000.0D)*0.012)*(ylyRebate/100.0)));
             this.hprem=Concate(((mPremAmt/1000.0D)*0.006)-(((mPremAmt/1000.0D)*0.006)*(hlyRebate/100.0)));
             this.qprem=mPremAmt*3;
             this.mprem=mPremAmt;   
             
             getAllRiders();
         }
    }

    private void getAllRiders()
    {
        dabSUMY=0;dabSUMH=0;dabSUMQ=0;dabSUMM=0;
        TrPremY=0;TrPremH=0;TrPremQ=0;TrPremM=0;
        if(!(Integer.toString(mDabSum).equals("0")))
        {
           long[] d=mappMIDlet.getDABRate1(mDabSum);
           dabSUMY=d[0];
           dabSUMH=d[1];
           dabSUMQ=d[2];
           dabSUMM=d[3];
        }

        if(!(Long.toString(mTermRiderSA).equals("0")))
        {
          long[] t=mappMIDlet.getTermRiderSum(mTermRiderSA);
          TrPremY=t[0];
          TrPremH=t[1];
          TrPremQ=t[2];
          TrPremM=t[3];  
        }
        this.yprem =this.yprem + dabSUMY+TrPremY;
        this.hprem =this.hprem + dabSUMH+TrPremH;
        this.qprem =this.qprem + dabSUMQ+TrPremQ;
        this.mprem =this.mprem + dabSUMM+TrPremM;
    }
    
    /*public long[] getLArate()
    {        
         int Index=mTerm-10+2;//2 is offset of TermRangeRow and PremRate
    
         Reader rd=new Reader(mappMIDlet);
         int rateIndex[]=new int[]{0,1};   

         rd.getRowColData("props/Special Plans/plan165/SLLoyaAddiRate2.txt",Index, rateIndex);
         Vector data=rd.getrequiredData();

         double dataTemp = 0,dataTemp1 = 0;

         if(data.size()>0)
         {
             dataTemp=Double.parseDouble((String)data.elementAt(0)); 

             dataTemp1=Double.parseDouble((String)data.elementAt(1));      
         }
         //System.out.println("RAte > " + mLARate);
         if(mLARate.equals("6%"))
         {
          //   //System.out.println("RAte > " + dataTemp + "No of unit " + noOfUnits);
            //  //System.out.println("Rate as per 6 % " + ((((dataTemp/1000.0D)*(noOfUnits/1000.0D))/2)));
             return new long[]{Concate((((dataTemp/1000.0D)*(noOfUnits/1000.0D))/2))};
             
         }else if(mLARate.equals("10%"))
         {
           //  //System.out.println("Rate as per 10 % " + Concate((((dataTemp1/1000.0D)*(noOfUnits/1000.0D))/2)));
             return new long[]{Concate((((dataTemp1/1000.0D)*(noOfUnits/1000.0D))/2))};
         }else
         {
          //   //System.out.println("Rate as per 6 and 10 % " + Concate((((dataTemp1/1000.0D)*(noOfUnits/1000.0D))/2)));
             long a = Concate((((dataTemp/1000.0D)*(noOfUnits/1000.0D))/2));
             long b = Concate((((dataTemp1/1000.0D)*(noOfUnits/1000.0D))/2));
             return new long[]{a,b};
         }
    }*/


    public long[] getLArate()
    {        
         int Index=mTerm-10+2;//2 is offset of TermRangeRow and PremRate
    
         Reader rd=new Reader(mappMIDlet);
         int rateIndex[]=new int[]{0,1};   

         rd.getRowColData("props/Special Plans/plan165/SLLoyaAddiRate2.txt",Index, rateIndex);
         Vector data=rd.getrequiredData();

         double dataTemp = 0,dataTemp1 = 0;

          if(data.size()>0)
         {
             dataTemp=Double.parseDouble((String)data.elementAt(0)); 

             dataTemp1=Double.parseDouble((String)data.elementAt(1));      
         }

         if(mLARate.equals("6%"))
         {
              //System.out.println("Rate as per 6 % " + Concate((((dataTemp1/1000.0D)*(noOfUnits/1000.0D))/2)));
             return new long[]{Concate((((dataTemp/1000.0D)*(noOfUnits/1000.0D))/2))};
             
         }else if(mLARate.equals("10%"))
         {
             //System.out.println("Rate as per 10 % " + Concate((((dataTemp1/1000.0D)*(noOfUnits/1000.0D))/2)));
             return new long[]{Concate((((dataTemp1/1000.0D)*(noOfUnits/1000.0D))/2))};
         }else
         {
            //System.out.println("Rate as per 6 and 10 % " + Concate((((dataTemp1/1000.0D)*(noOfUnits/1000.0D))/2)));
             return new long[]{Concate((((dataTemp/1000.0D)*(noOfUnits/1000.0D))/2)),Concate((((dataTemp1/1000.0D)*(noOfUnits/1000.0D))/2))};
         }
    }

    private long Concate(double mMaturitySA)
    {
     //   //System.out.println("Main MSA :: >>> "+mMaturitySA);
        String msaD= Double.toString(mMaturitySA);
        String msaafterDec = msaD.substring(msaD.indexOf('.')+ 1,msaD.length())+"00000";
        String msa1=  msaafterDec.substring(0,2);
        String msa2= msaafterDec.substring(2,msaafterDec.length());
        String main0= msaD.substring(0,msaD.indexOf('.'));

        String msa2new="";

     //   //System.out.println("MSA 2 >> "+msa2+ " "+msa2.substring(3,4) );
        if(msa2.length()>3)
        {
            if(Integer.parseInt(msa2.substring(0,2))>=50)
            {
                msa2new = Integer.toString(Integer.parseInt(msa2.substring(0,4))+1);
              //  //System.out.println("msa2 ????? "+msa2+"in IF>> "+msa2new);
            }else
            {
                msa2new = msa2.substring(0,4);
               // //System.out.println("msa2 ????? "+msa2+"in else >> "+msa2new);
            }
        }else
        {
            msa2new = msa2.substring(0,4);
        }

        return Long.parseLong(main0+msa1+msa2new);
    }

    private String getModePremium()
    {
        if(mMode.equals("Yearly"))
        {
            yprem=Concate(((mPremAmt/1000.0D)*0.012)-(((mPremAmt/1000.0D)*0.012)*(ylyRebate/100.0)));
            getAllRiders();
            return "Yly- Rs." + yprem;
        }else if(mMode.equals("Half-Yearly"))
        {
             hprem=Concate(((mPremAmt/1000.0D)*0.006)-(((mPremAmt/1000.0D)*0.006)*(hlyRebate/100.0)));
             getAllRiders();
             return  "Hly- Rs." + hprem;
        }else if(mMode.equals("Quarterly"))
        {
            qprem=mPremAmt*3;
            getAllRiders();
            return "Qly- Rs." + qprem;
        }else if(mMode.equals("Monthly"))
        {
           this.mprem=mPremAmt;
            getAllRiders();
            return  "Mly- Rs." + mprem;
        }
        return "";
    }
}

