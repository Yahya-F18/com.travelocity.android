package cd3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LayoutFlexItemElement;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.SourceDebugExtension;
import p396l2.C42759h;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: EGDSCenteredSheetSize.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u001d\u0010\u0003\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u001d\u0010\u0004\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u000b\u0010\b\u001a\u0004\b\f\u0010\nj\u0002\b\rj\u0002\b\u000e\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u000f"}, m122960d2 = {"Lcd3/c;", "", "Ll2/h;", LayoutFlexItemElement.JSON_PROPERTY_MIN_WIDTH, LayoutFlexItemElement.JSON_PROPERTY_MAX_WIDTH, "<init>", "(Ljava/lang/String;IFF)V", "d", "F", "i", "()F", "e", "b", PhoneLaunchActivity.TAG, "g", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: cd3.c */
/* loaded from: classes7.dex */
public final class EnumC7989c {

    /* renamed from: f */
    public static final EnumC7989c f41016f = new EnumC7989c("SMALL", 0, C42759h.m134762p(280), C42759h.m134762p(480));

    /* renamed from: g */
    public static final EnumC7989c f41017g = new EnumC7989c("MEDIUM", 1, C42759h.m134762p(520), C42759h.m134762p(720));

    /* renamed from: h */
    public static final /* synthetic */ EnumC7989c[] f41018h;

    /* renamed from: i */
    public static final /* synthetic */ EnumEntries f41019i;

    /* renamed from: d, reason: from kotlin metadata */
    public final float minWidth;

    /* renamed from: e, reason: from kotlin metadata */
    public final float maxWidth;

    static {
        EnumC7989c[] enumC7989cArrM32921a = m32921a();
        f41018h = enumC7989cArrM32921a;
        f41019i = EnumEntriesKt.m123683a(enumC7989cArrM32921a);
    }

    public EnumC7989c(String str, int i14, float f14, float f15) {
        this.minWidth = f14;
        this.maxWidth = f15;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC7989c[] m32921a() {
        return new EnumC7989c[]{f41016f, f41017g};
    }

    public static EnumC7989c valueOf(String str) {
        return (EnumC7989c) Enum.valueOf(EnumC7989c.class, str);
    }

    public static EnumC7989c[] values() {
        return (EnumC7989c[]) f41018h.clone();
    }

    /* renamed from: b, reason: from getter */
    public final float getMaxWidth() {
        return this.maxWidth;
    }

    /* renamed from: i, reason: from getter */
    public final float getMinWidth() {
        return this.minWidth;
    }
}
