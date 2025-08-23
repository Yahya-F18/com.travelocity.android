package kotlin;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import kotlin.AbstractC32881x0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import qr1.C62959d;
import zc3.AbstractC87105b;

/* compiled from: QuickAccessFilterPillData.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0005\u0012\u000e\u0010\u0018\u0016B?\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u000f\u001a\u0004\b\u000e\u0010\u0011R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001a\u001a\u0004\b\u0012\u0010\u001bR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u000f\u001a\u0004\b\u0016\u0010\u0011\u0082\u0001\u0005\u001c\u001d\u001e\u001f ¨\u0006!"}, m122960d2 = {"Lhr2/r0;", "", "", PillElement.JSON_PROPERTY_LABEL, "", "isActive", "accessibilityDescription", "Lzc3/b;", "type", "Lhr2/x0;", "clickAction", "id", "<init>", "(Ljava/lang/String;ZLjava/lang/String;Lzc3/b;Lhr2/x0;Ljava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "()Ljava/lang/String;", "b", "Z", PhoneLaunchActivity.TAG, "()Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lzc3/b;", "e", "()Lzc3/b;", "Lhr2/x0;", "()Lhr2/x0;", "Lhr2/r0$a;", "Lhr2/r0$b;", "Lhr2/r0$c;", "Lhr2/r0$d;", "Lhr2/r0$e;", "sort-and-filter_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hr2.r0 */
/* loaded from: classes2.dex */
public abstract class AbstractC32855r0 {

    /* renamed from: g */
    public static final int f123795g = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String label;

    /* renamed from: b, reason: from kotlin metadata */
    public final boolean isActive;

    /* renamed from: c, reason: from kotlin metadata */
    public final String accessibilityDescription;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final AbstractC87105b type;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final AbstractC32881x0 clickAction;

    /* renamed from: f, reason: from kotlin metadata */
    public final String id;

    /* compiled from: QuickAccessFilterPillData.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eR\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lhr2/r0$a;", "Lhr2/r0;", "", PillElement.JSON_PROPERTY_LABEL, "", "isActive", "Lzc3/b;", "type", "Lhr2/x0$a;", "clickAction", "accessibilityDescription", "Lqr1/d;", IconElement.JSON_PROPERTY_ICON, "<init>", "(Ljava/lang/String;ZLzc3/b;Lhr2/x0$a;Ljava/lang/String;Lqr1/d;)V", "h", "Lqr1/d;", "g", "()Lqr1/d;", "sort-and-filter_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hr2.r0$a */
    public static final class a extends AbstractC32855r0 {

        /* renamed from: i */
        public static final int f123802i = C62959d.f251130g;

        /* renamed from: h, reason: from kotlin metadata */
        public final C62959d icon;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull String label, boolean z14, @NotNull AbstractC87105b type, @NotNull AbstractC32881x0.a clickAction, String str, C62959d c62959d) {
            super(label, z14, str, type, clickAction, null, 32, null);
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(clickAction, "clickAction");
            this.icon = c62959d;
        }

        /* renamed from: g, reason: from getter */
        public final C62959d getIcon() {
            return this.icon;
        }
    }

    /* compiled from: QuickAccessFilterPillData.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eR\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lhr2/r0$b;", "Lhr2/r0;", "", PillElement.JSON_PROPERTY_LABEL, "", "isActive", "Lzc3/b;", "type", "Lhr2/x0$b;", "clickAction", "accessibilityDescription", "Lqr1/d;", IconElement.JSON_PROPERTY_ICON, "<init>", "(Ljava/lang/String;ZLzc3/b;Lhr2/x0$b;Ljava/lang/String;Lqr1/d;)V", "h", "Lqr1/d;", "g", "()Lqr1/d;", "sort-and-filter_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hr2.r0$b */
    public static final class b extends AbstractC32855r0 {

        /* renamed from: i */
        public static final int f123804i = C62959d.f251130g;

        /* renamed from: h, reason: from kotlin metadata */
        public final C62959d icon;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull String label, boolean z14, @NotNull AbstractC87105b type, @NotNull AbstractC32881x0.b clickAction, String str, C62959d c62959d) {
            super(label, z14, str, type, clickAction, null, 32, null);
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(clickAction, "clickAction");
            this.icon = c62959d;
        }

        /* renamed from: g, reason: from getter */
        public final C62959d getIcon() {
            return this.icon;
        }
    }

    /* compiled from: QuickAccessFilterPillData.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lhr2/r0$c;", "Lhr2/r0;", "", PillElement.JSON_PROPERTY_LABEL, "", "isActive", "Lhr2/x0$b;", "clickAction", "accessibilityDescription", "<init>", "(Ljava/lang/String;ZLhr2/x0$b;Ljava/lang/String;)V", "sort-and-filter_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hr2.r0$c */
    public static final class c extends AbstractC32855r0 {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(@NotNull String label, boolean z14, @NotNull AbstractC32881x0.b clickAction, String str) {
            super(label, z14, str, AbstractC87105b.b.f360155b, clickAction, null, 32, null);
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(clickAction, "clickAction");
        }
    }

    /* compiled from: QuickAccessFilterPillData.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lhr2/r0$d;", "Lhr2/r0;", "", PillElement.JSON_PROPERTY_LABEL, "", "isActive", "Lzc3/b;", "type", "Lhr2/x0$c;", "clickAction", "accessibilityDescription", "quickFilterId", "Lqr1/d;", IconElement.JSON_PROPERTY_ICON, "<init>", "(Ljava/lang/String;ZLzc3/b;Lhr2/x0$c;Ljava/lang/String;Ljava/lang/String;Lqr1/d;)V", "h", "Ljava/lang/String;", "getQuickFilterId", "()Ljava/lang/String;", "i", "Lqr1/d;", "g", "()Lqr1/d;", "sort-and-filter_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hr2.r0$d */
    public static final class d extends AbstractC32855r0 {

        /* renamed from: j */
        public static final int f123806j = C62959d.f251130g;

        /* renamed from: h, reason: from kotlin metadata */
        public final String quickFilterId;

        /* renamed from: i, reason: from kotlin metadata */
        public final C62959d icon;

        public /* synthetic */ d(String str, boolean z14, AbstractC87105b abstractC87105b, AbstractC32881x0.c cVar, String str2, String str3, C62959d c62959d, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, z14, abstractC87105b, cVar, str2, (i14 & 32) != 0 ? null : str3, (i14 & 64) != 0 ? null : c62959d);
        }

        /* renamed from: g, reason: from getter */
        public final C62959d getIcon() {
            return this.icon;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(@NotNull String label, boolean z14, @NotNull AbstractC87105b type, @NotNull AbstractC32881x0.c clickAction, String str, String str2, C62959d c62959d) {
            super(label, z14, str, type, clickAction, str2, null);
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(clickAction, "clickAction");
            this.quickFilterId = str2;
            this.icon = c62959d;
        }
    }

    /* compiled from: QuickAccessFilterPillData.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eR\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lhr2/r0$e;", "Lhr2/r0;", "", PillElement.JSON_PROPERTY_LABEL, "", "isActive", "Lhr2/x0$d;", "clickAction", "accessibilityDescription", "Lzc3/b;", "type", "Lqr1/d;", IconElement.JSON_PROPERTY_ICON, "<init>", "(Ljava/lang/String;ZLhr2/x0$d;Ljava/lang/String;Lzc3/b;Lqr1/d;)V", "h", "Lqr1/d;", "g", "()Lqr1/d;", "sort-and-filter_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hr2.r0$e */
    public static final class e extends AbstractC32855r0 {

        /* renamed from: i */
        public static final int f123809i = C62959d.f251130g;

        /* renamed from: h, reason: from kotlin metadata */
        public final C62959d icon;

        public /* synthetic */ e(String str, boolean z14, AbstractC32881x0.d dVar, String str2, AbstractC87105b abstractC87105b, C62959d c62959d, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, z14, dVar, str2, abstractC87105b, (i14 & 32) != 0 ? null : c62959d);
        }

        /* renamed from: g, reason: from getter */
        public final C62959d getIcon() {
            return this.icon;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(@NotNull String label, boolean z14, @NotNull AbstractC32881x0.d clickAction, String str, @NotNull AbstractC87105b type, C62959d c62959d) {
            super(label, z14, str, type, clickAction, null, 32, null);
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(clickAction, "clickAction");
            Intrinsics.checkNotNullParameter(type, "type");
            this.icon = c62959d;
        }
    }

    public /* synthetic */ AbstractC32855r0(String str, boolean z14, String str2, AbstractC87105b abstractC87105b, AbstractC32881x0 abstractC32881x0, String str3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, z14, str2, abstractC87105b, abstractC32881x0, str3);
    }

    /* renamed from: a, reason: from getter */
    public final String getAccessibilityDescription() {
        return this.accessibilityDescription;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final AbstractC32881x0 getClickAction() {
        return this.clickAction;
    }

    /* renamed from: c, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final AbstractC87105b getType() {
        return this.type;
    }

    /* renamed from: f, reason: from getter */
    public final boolean getIsActive() {
        return this.isActive;
    }

    public AbstractC32855r0(String str, boolean z14, String str2, AbstractC87105b abstractC87105b, AbstractC32881x0 abstractC32881x0, String str3) {
        this.label = str;
        this.isActive = z14;
        this.accessibilityDescription = str2;
        this.type = abstractC87105b;
        this.clickAction = abstractC32881x0;
        this.id = str3;
    }

    public /* synthetic */ AbstractC32855r0(String str, boolean z14, String str2, AbstractC87105b abstractC87105b, AbstractC32881x0 abstractC32881x0, String str3, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, z14, str2, abstractC87105b, abstractC32881x0, (i14 & 32) != 0 ? null : str3, null);
    }
}
