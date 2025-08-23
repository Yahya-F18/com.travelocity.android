package c23;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import d23.EnumC21203e;
import g23.MigrationParams;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import o03.Layout;

/* compiled from: NavigationInfo.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0007\u0018\u00002\u00020\u0001BM\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\n\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001a\u001a\u0004\b\u000f\u0010\u001cR\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001d\u001a\u0004\b\u0013\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Lc23/b;", "", "Lo03/c7;", "nextLayout", "Lc23/e;", "nextScreenContext", "", "isSingleTop", "Ld23/e;", "sharedUIScreen", "fromScreen", "Lg23/b;", "migrationParams", "<init>", "(Lo03/c7;Lc23/e;ZLd23/e;Ld23/e;Lg23/b;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lo03/c7;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lo03/c7;", "b", "Lc23/e;", "d", "()Lc23/e;", "Z", PhoneLaunchActivity.TAG, "()Z", "Ld23/e;", "e", "()Ld23/e;", "Lg23/b;", "()Lg23/b;", "ui_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: c23.b */
/* loaded from: classes3.dex */
public final class C7435b {

    /* renamed from: a, reason: from kotlin metadata */
    public final Layout nextLayout;

    /* renamed from: b, reason: from kotlin metadata */
    public final AbstractC7438e nextScreenContext;

    /* renamed from: c, reason: from kotlin metadata */
    public final boolean isSingleTop;

    /* renamed from: d, reason: from kotlin metadata */
    public final EnumC21203e sharedUIScreen;

    /* renamed from: e, reason: from kotlin metadata */
    public final EnumC21203e fromScreen;

    /* renamed from: f, reason: from kotlin metadata */
    public final MigrationParams migrationParams;

    public C7435b() {
        this(null, null, false, null, null, null, 63, null);
    }

    /* renamed from: a, reason: from getter */
    public final EnumC21203e getFromScreen() {
        return this.fromScreen;
    }

    /* renamed from: b, reason: from getter */
    public final MigrationParams getMigrationParams() {
        return this.migrationParams;
    }

    /* renamed from: c, reason: from getter */
    public final Layout getNextLayout() {
        return this.nextLayout;
    }

    /* renamed from: d, reason: from getter */
    public final AbstractC7438e getNextScreenContext() {
        return this.nextScreenContext;
    }

    /* renamed from: e, reason: from getter */
    public final EnumC21203e getSharedUIScreen() {
        return this.sharedUIScreen;
    }

    /* renamed from: f, reason: from getter */
    public final boolean getIsSingleTop() {
        return this.isSingleTop;
    }

    public C7435b(Layout layout, AbstractC7438e abstractC7438e, boolean z14, EnumC21203e enumC21203e, EnumC21203e enumC21203e2, MigrationParams migrationParams) {
        this.nextLayout = layout;
        this.nextScreenContext = abstractC7438e;
        this.isSingleTop = z14;
        this.sharedUIScreen = enumC21203e;
        this.fromScreen = enumC21203e2;
        this.migrationParams = migrationParams;
    }

    public /* synthetic */ C7435b(Layout layout, AbstractC7438e abstractC7438e, boolean z14, EnumC21203e enumC21203e, EnumC21203e enumC21203e2, MigrationParams migrationParams, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : layout, (i14 & 2) != 0 ? null : abstractC7438e, (i14 & 4) != 0 ? true : z14, (i14 & 8) != 0 ? null : enumC21203e, (i14 & 16) != 0 ? null : enumC21203e2, (i14 & 32) != 0 ? null : migrationParams);
    }
}
