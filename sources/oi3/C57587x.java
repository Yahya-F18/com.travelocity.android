package oi3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.C41405k;
import org.jetbrains.annotations.NotNull;

/* compiled from: InternalSettings.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u001a\u0010\r\u001a\u00020\n8FX\u0087\u0004¢\u0006\f\u0012\u0004\b\f\u0010\u0003\u001a\u0004\b\u0007\u0010\u000b¨\u0006\u000e"}, m122960d2 = {"Loi3/x;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "b", "Ljava/lang/String;", "customUserAgent", "", "()Z", "isUnityApp$annotations", "isUnityApp", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: oi3.x */
/* loaded from: classes8.dex */
public final class C57587x {

    /* renamed from: a */
    @NotNull
    public static final C57587x f228936a = new C57587x();

    /* renamed from: b, reason: from kotlin metadata */
    public static volatile String customUserAgent;

    @JvmStatic
    /* renamed from: a */
    public static final String m180058a() {
        return customUserAgent;
    }

    /* renamed from: b */
    public static final boolean m180059b() {
        String str = customUserAgent;
        return Intrinsics.m123810e(str != null ? Boolean.valueOf(C41405k.m130413P(str, "Unity.", false, 2, null)) : null, Boolean.TRUE);
    }
}
