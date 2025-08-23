package gg0;

import bf0.InterfaceC6448a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.gson.AbstractC19433k;
import com.google.gson.C19430h;
import com.google.gson.C19435m;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: MiscUtils.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a5\u0010\t\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u0017\u0010\r\u001a\u00020\f*\u0006\u0012\u0002\b\u00030\u000bH\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\u001b\u0010\u0010\u001a\u00020\f*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u000fH\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0013\u0010\u0013\u001a\u00020\f*\u00020\u0012H\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0013\u0010\u0016\u001a\u00020\f*\u00020\u0015H\u0000¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"", "times", "", "retryDelayNs", "Lbf0/a;", "internalLogger", "Lkotlin/Function0;", "", "block", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(IJLbf0/a;Lkotlin/jvm/functions/Function0;)Z", "", "Lcom/google/gson/k;", "b", "(Ljava/lang/Iterable;)Lcom/google/gson/k;", "", "d", "(Ljava/util/Map;)Lcom/google/gson/k;", "Lorg/json/JSONObject;", "e", "(Lorg/json/JSONObject;)Lcom/google/gson/k;", "Lorg/json/JSONArray;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lorg/json/JSONArray;)Lcom/google/gson/k;", "dd-sdk-android-core_release"}, m122961k = 2, m122962mv = {1, 7, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: gg0.f */
/* loaded from: classes17.dex */
public final class C29928f {
    /* renamed from: a */
    public static final boolean m89294a(int i14, long j14, @NotNull InterfaceC6448a interfaceC6448a, @NotNull Function0<Boolean> block) {
        InterfaceC6448a internalLogger = interfaceC6448a;
        Intrinsics.checkNotNullParameter(internalLogger, "internalLogger");
        Intrinsics.checkNotNullParameter(block, "block");
        long jNanoTime = System.nanoTime() - j14;
        int i15 = 1;
        boolean zBooleanValue = false;
        while (i15 <= i14 && !zBooleanValue) {
            if (System.nanoTime() - jNanoTime >= j14) {
                try {
                    zBooleanValue = block.invoke().booleanValue();
                } catch (Exception e14) {
                    InterfaceC6448a.b.m28026b(internalLogger, InterfaceC6448a.c.ERROR, C41063f.m123530q(InterfaceC6448a.d.MAINTAINER, InterfaceC6448a.d.TELEMETRY), C29927e.f111652d, e14, false, null, 48, null);
                    zBooleanValue = false;
                }
                jNanoTime = System.nanoTime();
                i15++;
            }
            internalLogger = interfaceC6448a;
        }
        return zBooleanValue;
    }

    @NotNull
    /* renamed from: b */
    public static final AbstractC19433k m89295b(@NotNull Iterable<?> iterable) {
        Intrinsics.checkNotNullParameter(iterable, "<this>");
        C19430h c19430h = new C19430h();
        Iterator<?> it = iterable.iterator();
        while (it.hasNext()) {
            c19430h.m53950u(C29925c.f111649a.m89291b(it.next()));
        }
        return c19430h;
    }

    @NotNull
    /* renamed from: c */
    public static final AbstractC19433k m89296c(@NotNull JSONArray jSONArray) {
        Intrinsics.checkNotNullParameter(jSONArray, "<this>");
        C19430h c19430h = new C19430h();
        int length = jSONArray.length();
        for (int i14 = 0; i14 < length; i14++) {
            c19430h.m53950u(C29925c.f111649a.m89291b(jSONArray.get(i14)));
        }
        return c19430h;
    }

    @NotNull
    /* renamed from: d */
    public static final AbstractC19433k m89297d(@NotNull Map<?, ?> map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        C19435m c19435m = new C19435m();
        for (Map.Entry<?, ?> entry : map.entrySet()) {
            c19435m.m53972u(String.valueOf(entry.getKey()), C29925c.f111649a.m89291b(entry.getValue()));
        }
        return c19435m;
    }

    @NotNull
    /* renamed from: e */
    public static final AbstractC19433k m89298e(@NotNull JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        C19435m c19435m = new C19435m();
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys()");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            c19435m.m53972u(next, C29925c.f111649a.m89291b(jSONObject.get(next)));
        }
        return c19435m;
    }
}
