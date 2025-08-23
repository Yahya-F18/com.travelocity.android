package f12;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: Option.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0006\bR\u0014\u0010\u0005\u001a\u00020\u00028gX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028gX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0004\u0082\u0001\u0002\t\n¨\u0006\u000b"}, m122960d2 = {"Lf12/c;", "", "", "getIcon", "()I", IconElement.JSON_PROPERTY_ICON, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "iconTint", "b", "Lf12/c$a;", "Lf12/c$b;", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: f12.c */
/* loaded from: classes19.dex */
public interface InterfaceC26255c {

    /* compiled from: Option.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\t\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\f\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u000b\u0010\b¨\u0006\r"}, m122960d2 = {"Lf12/c$a;", "Lf12/c;", "<init>", "()V", "", "b", "I", "getIcon", "()I", IconElement.JSON_PROPERTY_ICON, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "iconTint", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: f12.c$a */
    public static final class a implements InterfaceC26255c {

        /* renamed from: a */
        @NotNull
        public static final a f95235a = new a();

        /* renamed from: b, reason: from kotlin metadata */
        public static final int icon = C18515R.drawable.icon__check_circle;

        /* renamed from: c, reason: from kotlin metadata */
        public static final int iconTint = C18515R.color.accent__4;

        @Override // f12.InterfaceC26255c
        /* renamed from: a */
        public int mo77931a() {
            return iconTint;
        }

        @Override // f12.InterfaceC26255c
        public int getIcon() {
            return icon;
        }
    }

    /* compiled from: Option.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\t\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\f\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u000b\u0010\b¨\u0006\r"}, m122960d2 = {"Lf12/c$b;", "Lf12/c;", "<init>", "()V", "", "b", "I", "getIcon", "()I", IconElement.JSON_PROPERTY_ICON, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "iconTint", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: f12.c$b */
    public static final class b implements InterfaceC26255c {

        /* renamed from: a */
        @NotNull
        public static final b f95238a = new b();

        /* renamed from: b, reason: from kotlin metadata */
        public static final int icon = C18515R.drawable.icon__clear;

        /* renamed from: c, reason: from kotlin metadata */
        public static final int iconTint = C18515R.color.accent__5;

        @Override // f12.InterfaceC26255c
        /* renamed from: a */
        public int mo77931a() {
            return iconTint;
        }

        @Override // f12.InterfaceC26255c
        public int getIcon() {
            return icon;
        }
    }

    /* renamed from: a */
    int mo77931a();

    int getIcon();
}
