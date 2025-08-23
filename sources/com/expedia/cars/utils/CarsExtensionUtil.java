package com.expedia.cars.utils;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CarsExtensionUtil.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J.\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00052\u0016\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0005¨\u0006\b"}, m122960d2 = {"Lcom/expedia/cars/utils/CarsExtensionUtil;", "", "<init>", "()V", "extractExtension", "", "", "originalExtensions", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class CarsExtensionUtil {
    public static final int $stable = 0;

    public final Map<String, Object> extractExtension(Map<String, ? extends Object> originalExtensions) {
        Object obj;
        if (originalExtensions == null || (obj = originalExtensions.get("analytics")) == null) {
            return null;
        }
        Iterator it = ((ArrayList) obj).iterator();
        if (it.hasNext()) {
            return (HashMap) it.next();
        }
        return null;
    }
}
