package cw3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: SystemProps.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\u001a\u0019\u0010\u0002\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\"\u001a\u0010\b\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007¨\u0006\t"}, m122960d2 = {"", "propertyName", "b", "(Ljava/lang/String;)Ljava/lang/String;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "()I", "AVAILABLE_PROCESSORS", "kotlinx-coroutines-core"}, m122961k = 5, m122962mv = {2, 0, 0}, m122964xi = 48, m122965xs = "kotlinx/coroutines/internal/SystemPropsKt")
/* renamed from: cw3.e0 */
/* loaded from: classes11.dex */
public final /* synthetic */ class C20879e0 {

    /* renamed from: a */
    public static final int f71947a = Runtime.getRuntime().availableProcessors();

    /* renamed from: a */
    public static final int m61056a() {
        return f71947a;
    }

    /* renamed from: b */
    public static final String m61057b(@NotNull String str) {
        try {
            return System.getProperty(str);
        } catch (SecurityException unused) {
            return null;
        }
    }
}
