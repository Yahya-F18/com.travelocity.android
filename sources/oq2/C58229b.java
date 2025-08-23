package oq2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p420m0.C45725d;
import xb3.EnumC82438h;

/* compiled from: ShareBannerHelper.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\n\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\tR\u0017\u0010\u000e\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0014\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\f\u0010\u0013R\u0017\u0010\u0016\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0017"}, m122960d2 = {"Loq2/b;", "", "Lm0/d;", "screenSize", "<init>", "(ILkotlin/jvm/internal/DefaultConstructorMarker;)V", "Lxb3/h;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lxb3/h;", "()Lxb3/h;", "buttonSize", "", "b", "Z", "isSmallScreen", "()Z", "Lmd3/a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd3/a;", "()Lmd3/a;", "textStyleHeader", "d", "textStyleSubHeader", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: oq2.b */
/* loaded from: classes2.dex */
public final class C58229b {

    /* renamed from: e */
    public static final int f231593e = AbstractC52073a.f208120e;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final EnumC82438h buttonSize;

    /* renamed from: b, reason: from kotlin metadata */
    public final boolean isSmallScreen;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final AbstractC52073a textStyleHeader;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final AbstractC52073a textStyleSubHeader;

    public /* synthetic */ C58229b(int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(i14);
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final EnumC82438h getButtonSize() {
        return this.buttonSize;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final AbstractC52073a getTextStyleHeader() {
        return this.textStyleHeader;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final AbstractC52073a getTextStyleSubHeader() {
        return this.textStyleSubHeader;
    }

    public C58229b(int i14) {
        C45725d.Companion companion = C45725d.INSTANCE;
        EnumC82438h enumC82438h = C45725d.m144061t(i14, companion.m144069d()) ? EnumC82438h.f340252f : (!C45725d.m144061t(i14, companion.m144072g()) && C45725d.m144061t(i14, companion.m144071f())) ? EnumC82438h.f340254h : EnumC82438h.f340253g;
        this.buttonSize = enumC82438h;
        boolean zM144061t = C45725d.m144061t(i14, companion.m144069d());
        this.isSmallScreen = zM144061t;
        this.textStyleHeader = zM144061t ? new AbstractC52073a.d(EnumC52076d.f208149f, EnumC52075c.f208141l, 0, null, 12, null) : new AbstractC52073a.e(EnumC52076d.f208149f, EnumC52075c.f208141l, 0, null, 12, null);
        this.textStyleSubHeader = zM144061t ? new AbstractC52073a.b(null, EnumC52075c.f208141l, 0, null, 13, null) : new AbstractC52073a.d(null, EnumC52075c.f208141l, 0, null, 13, null);
    }
}
