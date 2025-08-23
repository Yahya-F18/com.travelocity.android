package tz2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ClientInfoProvider.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\b\u001a\u0004\b\f\u0010\n¨\u0006\r"}, m122960d2 = {"Ltz2/h;", "Ltz2/c;", "", "pointOfSaleUrl", "googlePlacesApiKey", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getPointOfSaleUrl", "()Ljava/lang/String;", "b", "getGooglePlacesApiKey", "shared-ui-core_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tz2.h */
/* loaded from: classes2.dex */
public final class C74576h implements InterfaceC74571c {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String pointOfSaleUrl;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String googlePlacesApiKey;

    public C74576h(@NotNull String pointOfSaleUrl, @NotNull String googlePlacesApiKey) {
        Intrinsics.checkNotNullParameter(pointOfSaleUrl, "pointOfSaleUrl");
        Intrinsics.checkNotNullParameter(googlePlacesApiKey, "googlePlacesApiKey");
        this.pointOfSaleUrl = pointOfSaleUrl;
        this.googlePlacesApiKey = googlePlacesApiKey;
    }

    @Override // tz2.InterfaceC74571c
    @NotNull
    public String getGooglePlacesApiKey() {
        return this.googlePlacesApiKey;
    }

    @Override // tz2.InterfaceC74571c
    @NotNull
    public String getPointOfSaleUrl() {
        return this.pointOfSaleUrl;
    }

    public /* synthetic */ C74576h(String str, String str2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? "https://www.expedia.com/" : str, (i14 & 2) != 0 ? "empty" : str2);
    }
}
