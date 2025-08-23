package ku2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LayoutGridElement;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: GalleryListType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, m122960d2 = {"Lku2/a;", "", "", LayoutGridElement.JSON_PROPERTY_COLUMNS, "<init>", "(Ljava/lang/String;II)V", "d", "I", "b", "()I", "e", PhoneLaunchActivity.TAG, "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ku2.a */
/* loaded from: classes2.dex */
public final class EnumC42182a {

    /* renamed from: e */
    public static final EnumC42182a f167301e = new EnumC42182a("SINGLE_COLUMN", 0, 1);

    /* renamed from: f */
    public static final EnumC42182a f167302f = new EnumC42182a("GRID", 1, 3);

    /* renamed from: g */
    public static final /* synthetic */ EnumC42182a[] f167303g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f167304h;

    /* renamed from: d, reason: from kotlin metadata */
    public final int columns;

    static {
        EnumC42182a[] enumC42182aArrM132875a = m132875a();
        f167303g = enumC42182aArrM132875a;
        f167304h = EnumEntriesKt.m123683a(enumC42182aArrM132875a);
    }

    public EnumC42182a(String str, int i14, int i15) {
        this.columns = i15;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC42182a[] m132875a() {
        return new EnumC42182a[]{f167301e, f167302f};
    }

    public static EnumC42182a valueOf(String str) {
        return (EnumC42182a) Enum.valueOf(EnumC42182a.class, str);
    }

    public static EnumC42182a[] values() {
        return (EnumC42182a[]) f167303g.clone();
    }

    /* renamed from: b, reason: from getter */
    public final int getColumns() {
        return this.columns;
    }
}
