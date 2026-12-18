package com.alex;

import android.text.TextUtils;
import com.anythink.core.api.ErrorCode;

import com.applovin.sdk.AppLovinSdk;

import java.util.Map;

public class AlexMaxConst {

    private static final String ADAPTER_VERSION = "1.3.4";
    public static final String IS_ADAPTIVE = "is_adaptive";
    public static final String ADAPTIVE_TYPE = "adaptive_type";
    public static final String ADAPTIVE_WIDTH = "adaptive_width";
    public static final String INLINE_MAXIMUM_HEIGHT = "inline_maximum_height";
    public static final int ADAPTIVE_ANCHORED = 0;
    public static final int ADAPTIVE_INLINE = 1;



    public static final String KEY_REVENUE = "revenue";
    public static final String KEY_AD_UNIT_ID = "ad_unit_id";
    public static final String KEY_FORMAT = "format";
    public static final String KEY_NETWORK_NAME= "network_name";
    public static final String KEY_NETWORK_PLACEMENT_ID = "network_placement_id";
    public static final String KEY_PLACEMENT = "placement";
    public static final String KEY_COUNTRY_CODE = "country_code";
    public static final String KEY_CREATIVE_ID = "creative_id";



    public static class REWARD_EXTRA {
        public static final String REWARD_EXTRA_KEY_REWARD_AMOUNT = "alex_reward_amount";
        public static final String REWARD_EXTRA_KEY_REWARD_LABEL = "alex_reward_label";
    }

    public static String getNetworkVersion() {
        try {
            return AppLovinSdk.VERSION;
        } catch (Throwable e) {

        }
        return "";
    }

    public static Object getMaxUnitInfoObj(Map<String, Object> serverExtra) {
        try {
            for (String key : serverExtra.keySet()) {
                try {
                    if (key.contains("dynamic_unit_info")) {
                        return serverExtra.get(key);
                    }
                } catch (Throwable e) {
                }
            }
        } catch (Throwable e) {
        }

        return null;
    }


    public static double getMaxPriceValue(Map<String, Object> serverExtra) {
        try {
            for (String key : serverExtra.keySet()) {
                try {
                    if (key.contains("dynamic_max_price")) {
                        return Double.parseDouble(serverExtra.get(key).toString());
                    }
                } catch (Throwable e) {
                }
            }
        } catch (Throwable e) {
        }

        return -1;
    }


    public static final class NetworkFail {
        public final String code;
        public final String message;

        NetworkFail(String code, String message) {
            this.code = code;
            this.message = message;
        }
    }

    public static NetworkFail loadFail(int code, String message, String callbackName) {
        return networkFail(code, message, ErrorCode.LOAD_COMMON_ERROR, callbackName);
    }

    public static NetworkFail loadFail(String message, String callbackName) {
        return loadFail(0, message, callbackName);
    }

    public static NetworkFail loadFail(String code, String message, String callbackName) {
        return networkFail(code, message, ErrorCode.LOAD_COMMON_ERROR, callbackName);
    }

    public static NetworkFail showFail(int code, String message, String callbackName) {
        return networkFail(code, message, ErrorCode.SHOW_COMMON_ERROR, callbackName);
    }

    public static NetworkFail showFail(String message, String callbackName) {
        return showFail(0, message, callbackName);
    }

    public static NetworkFail showFail(String code, String message, String callbackName) {
        return networkFail(code, message, ErrorCode.SHOW_COMMON_ERROR, callbackName);
    }

    private static NetworkFail networkFail(int code, String message, String commonCode, String callbackName) {
        String channelCode = code != 0 ? String.valueOf(code) : "";
        return networkFail(channelCode, message, commonCode, callbackName);
    }

    private static NetworkFail networkFail(String code, String message, String commonCode, String callbackName) {
        String channelCode = code == null ? "" : code;
        if ("0".equals(channelCode)) {
            channelCode = "";
        } else {
            try {
                if (!TextUtils.isEmpty(channelCode)) {
                    int intCode = Integer.parseInt(channelCode);
                    channelCode = intCode != 0 ? String.valueOf(intCode) : "";
                }
            } catch (NumberFormatException ignored) {
            }
        }
        String channelMsg = message == null ? "" : message;
        boolean hasCode = !TextUtils.isEmpty(channelCode);
        boolean hasMsg = !TextUtils.isEmpty(channelMsg);
        if (hasCode && hasMsg) {
            return new NetworkFail(channelCode, channelMsg);
        }
        if (hasCode) {
            return new NetworkFail(channelCode, callbackName);
        }
        if (hasMsg) {
            return new NetworkFail(commonCode, channelMsg);
        }
        return new NetworkFail(commonCode, callbackName);
    }
}
