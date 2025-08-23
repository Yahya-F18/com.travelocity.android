package nh3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ih3.CarsDeepLinkParam;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import mh3.C52263a;
import mh3.CarsSearchFormParser;
import nh3.AbstractC55156b;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchFormDeepLinkRouter.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u000b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lnh3/c;", "", "Lmh3/b;", "carsSearchFormParser", "<init>", "(Lmh3/b;)V", "Lokhttp3/HttpUrl;", "deepLink", "Lnh3/d;", "b", "(Lokhttp3/HttpUrl;)Lnh3/d;", "Lnh3/b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lokhttp3/HttpUrl;)Lnh3/b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmh3/b;", "()Lmh3/b;", "search-entry_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: nh3.c */
/* loaded from: classes7.dex */
public final class C55157c {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final CarsSearchFormParser carsSearchFormParser;

    public C55157c(@NotNull CarsSearchFormParser carsSearchFormParser) {
        Intrinsics.checkNotNullParameter(carsSearchFormParser, "carsSearchFormParser");
        this.carsSearchFormParser = carsSearchFormParser;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final CarsSearchFormParser getCarsSearchFormParser() {
        return this.carsSearchFormParser;
    }

    /* renamed from: b */
    public final EnumC55158d m171640b(HttpUrl deepLink) {
        if (deepLink == null) {
            return null;
        }
        if (StringsKt.m130301U(deepLink.encodedPath(), "lodging", false, 2, null)) {
            return EnumC55158d.f218311d;
        }
        if (C52263a.m164368c(deepLink)) {
            return EnumC55158d.f218312e;
        }
        if (StringsKt.m130301U(deepLink.encodedPath(), "webview", false, 2, null)) {
            return EnumC55158d.f218313f;
        }
        return null;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC55156b m171641c(HttpUrl deepLink) {
        if (deepLink == null) {
            return new AbstractC55156b.c();
        }
        if (StringsKt.m130301U(deepLink.encodedPath(), "lodging", false, 2, null)) {
            return new AbstractC55156b.c();
        }
        if (!C52263a.m164368c(deepLink)) {
            return new AbstractC55156b.c();
        }
        CarsDeepLinkParam carsDeepLinkParamM164376c = this.carsSearchFormParser.m164376c(deepLink);
        return carsDeepLinkParamM164376c != null ? new AbstractC55156b.Car(carsDeepLinkParamM164376c) : new AbstractC55156b.c();
    }
}
