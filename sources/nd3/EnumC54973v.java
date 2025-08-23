package nd3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.SpacingElement;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: EGDSToolbarAttributesV2.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, m122960d2 = {"Lnd3/v;", "", "", SpacingElement.JSON_PROPERTY_MARGIN, "<init>", "(Ljava/lang/String;II)V", "d", "I", "b", "()I", "e", PhoneLaunchActivity.TAG, "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: nd3.v */
/* loaded from: classes7.dex */
public final class EnumC54973v {

    /* renamed from: e */
    public static final EnumC54973v f217488e = new EnumC54973v("SMALL", 0, C18376R.dimen.spacing__2x);

    /* renamed from: f */
    public static final EnumC54973v f217489f = new EnumC54973v("LARGE", 1, C18376R.dimen.spacing__8x);

    /* renamed from: g */
    public static final /* synthetic */ EnumC54973v[] f217490g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f217491h;

    /* renamed from: d, reason: from kotlin metadata */
    public final int margin;

    static {
        EnumC54973v[] enumC54973vArrM171106a = m171106a();
        f217490g = enumC54973vArrM171106a;
        f217491h = EnumEntriesKt.m123683a(enumC54973vArrM171106a);
    }

    public EnumC54973v(String str, int i14, int i15) {
        this.margin = i15;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC54973v[] m171106a() {
        return new EnumC54973v[]{f217488e, f217489f};
    }

    public static EnumC54973v valueOf(String str) {
        return (EnumC54973v) Enum.valueOf(EnumC54973v.class, str);
    }

    public static EnumC54973v[] values() {
        return (EnumC54973v[]) f217490g.clone();
    }

    /* renamed from: b, reason: from getter */
    public final int getMargin() {
        return this.margin;
    }
}
