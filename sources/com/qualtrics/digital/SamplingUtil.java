package com.qualtrics.digital;

import java.util.Random;

/* loaded from: classes11.dex */
public class SamplingUtil {
    public static boolean checkSampling(Double d14) {
        return d14.doubleValue() == 100.0d || new Random().nextDouble() * 100.0d <= d14.doubleValue();
    }
}
