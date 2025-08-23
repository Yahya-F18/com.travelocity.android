package ma3;

import com.expedia.bookings.androidcommon.util.ScreenDimensionProvider;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LayoutFlexItemElement;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.SourceDebugExtension;
import p396l2.C42759h;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: WindowWidthSizeClass.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001d\u0010\u0003\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\r"}, m122960d2 = {"Lma3/e;", "", "Ll2/h;", LayoutFlexItemElement.JSON_PROPERTY_MAX_WIDTH, "<init>", "(Ljava/lang/String;IF)V", "d", "F", "b", "()F", "e", PhoneLaunchActivity.TAG, "g", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ma3.e */
/* loaded from: classes7.dex */
public final class EnumC46542e {

    /* renamed from: e */
    public static final EnumC46542e f187004e = new EnumC46542e("COMPACT", 0, C42759h.m134762p(600));

    /* renamed from: f */
    public static final EnumC46542e f187005f = new EnumC46542e("MEDIUM", 1, C42759h.m134762p(ScreenDimensionProvider.APP_SHELL_EXPANDED_WIDTH_BREAKPOINT));

    /* renamed from: g */
    public static final EnumC46542e f187006g = new EnumC46542e("EXPANDED", 2, C42759h.INSTANCE.m134771b());

    /* renamed from: h */
    public static final /* synthetic */ EnumC46542e[] f187007h;

    /* renamed from: i */
    public static final /* synthetic */ EnumEntries f187008i;

    /* renamed from: d, reason: from kotlin metadata */
    public final float maxWidth;

    static {
        EnumC46542e[] enumC46542eArrM146645a = m146645a();
        f187007h = enumC46542eArrM146645a;
        f187008i = EnumEntriesKt.m123683a(enumC46542eArrM146645a);
    }

    public EnumC46542e(String str, int i14, float f14) {
        this.maxWidth = f14;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC46542e[] m146645a() {
        return new EnumC46542e[]{f187004e, f187005f, f187006g};
    }

    public static EnumC46542e valueOf(String str) {
        return (EnumC46542e) Enum.valueOf(EnumC46542e.class, str);
    }

    public static EnumC46542e[] values() {
        return (EnumC46542e[]) f187007h.clone();
    }

    /* renamed from: b, reason: from getter */
    public final float getMaxWidth() {
        return this.maxWidth;
    }
}
