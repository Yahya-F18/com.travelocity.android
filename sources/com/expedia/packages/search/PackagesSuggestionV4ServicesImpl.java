package com.expedia.packages.search;

import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.platformfeatures.abacus.ABTestEvaluator;
import com.expedia.bookings.scheduler.RxScheduler;
import com.expedia.bookings.scheduler.RxSchedulers;
import com.expedia.bookings.server.BexInterceptor;
import com.expedia.bookings.server.BexInterceptors;
import com.expedia.bookings.server.BexUrl;
import com.expedia.bookings.server.BexUrls;
import com.expedia.bookings.services.SuggestionV4Services;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.cars.utils.Navigation;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;
import ws3.AbstractC80857y;

/* compiled from: PackagesSuggestionV4ServicesImpl.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001Be\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\b\u0001\u0010\t\u001a\u00020\u0007\u0012\b\b\u0001\u0010\n\u001a\u00020\u0007\u0012\b\b\u0001\u0010\f\u001a\u00020\u000b\u0012\b\b\u0001\u0010\r\u001a\u00020\u000b\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J;\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00152\u0012\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u00180\u00172\u0006\u0010\u001b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u001fR\u0014\u0010\r\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001fR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010 R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010!R\u001b\u0010$\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%¨\u0006&"}, m122960d2 = {"Lcom/expedia/packages/search/PackagesSuggestionV4ServicesImpl;", "Lcom/expedia/bookings/services/SuggestionV4Services;", "", "essEndpoint", "gaiaEndPoint", "Lokhttp3/OkHttpClient;", "okHttpClient", "Lokhttp3/Interceptor;", "interceptor", "essInterceptor", "gaiaInterceptor", "Lws3/y;", "observeOn", "subscribeOn", "Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;", "abTestEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lokhttp3/OkHttpClient;Lokhttp3/Interceptor;Lokhttp3/Interceptor;Lokhttp3/Interceptor;Lws3/y;Lws3/y;Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "query", "", Navigation.NAV_IS_DEST_KEY, "Lws3/x;", "", "Lcom/expedia/bookings/data/SuggestionV4;", "observer", "packageType", "Lxs3/c;", "suggestPackagesV4", "(Ljava/lang/String;ZLws3/x;Ljava/lang/String;)Lxs3/c;", "Lws3/y;", "Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "isTypeAhead$delegate", "Lkotlin/Lazy;", "isTypeAhead", "()Z", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class PackagesSuggestionV4ServicesImpl extends SuggestionV4Services {
    public static final int $stable = 8;

    @NotNull
    private final ABTestEvaluator abTestEvaluator;

    /* renamed from: isTypeAhead$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy isTypeAhead;

    @NotNull
    private final AbstractC80857y observeOn;

    @NotNull
    private final AbstractC80857y subscribeOn;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PackagesSuggestionV4ServicesImpl(@BexUrl(url = BexUrls.ESS) @NotNull String essEndpoint, @BexUrl(url = BexUrls.GAIA) @NotNull String gaiaEndPoint, @NotNull OkHttpClient okHttpClient, @NotNull Interceptor interceptor, @BexInterceptor(BexInterceptors.ESS) @NotNull Interceptor essInterceptor, @BexInterceptor(BexInterceptors.GAIA) @NotNull Interceptor gaiaInterceptor, @RxScheduler(RxSchedulers.MAIN) @NotNull AbstractC80857y observeOn, @RxScheduler(RxSchedulers.f48984IO) @NotNull AbstractC80857y subscribeOn, @NotNull ABTestEvaluator abTestEvaluator, @NotNull TnLEvaluator tnLEvaluator) {
        super(essEndpoint, gaiaEndPoint, okHttpClient, interceptor, essInterceptor, gaiaInterceptor, observeOn, subscribeOn, abTestEvaluator);
        Intrinsics.checkNotNullParameter(essEndpoint, "essEndpoint");
        Intrinsics.checkNotNullParameter(gaiaEndPoint, "gaiaEndPoint");
        Intrinsics.checkNotNullParameter(okHttpClient, "okHttpClient");
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        Intrinsics.checkNotNullParameter(essInterceptor, "essInterceptor");
        Intrinsics.checkNotNullParameter(gaiaInterceptor, "gaiaInterceptor");
        Intrinsics.checkNotNullParameter(observeOn, "observeOn");
        Intrinsics.checkNotNullParameter(subscribeOn, "subscribeOn");
        Intrinsics.checkNotNullParameter(abTestEvaluator, "abTestEvaluator");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        this.observeOn = observeOn;
        this.subscribeOn = subscribeOn;
        this.abTestEvaluator = abTestEvaluator;
        this.tnLEvaluator = tnLEvaluator;
        this.isTypeAhead = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.packages.search.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(PackagesSuggestionV4ServicesImpl.isTypeAhead_delegate$lambda$0(this.f53873d));
            }
        });
    }

    private final boolean isTypeAhead() {
        return ((Boolean) this.isTypeAhead.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isTypeAhead_delegate$lambda$0(PackagesSuggestionV4ServicesImpl packagesSuggestionV4ServicesImpl) {
        return packagesSuggestionV4ServicesImpl.tnLEvaluator.isVariantOne(TnLMVTValue.PACKAGES_SEARCH_TYPEAHEAD_REGIONS, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x002a  */
    @Override // com.expedia.bookings.services.SuggestionV4Services, com.expedia.bookings.services.ISuggestionV4Services
    @org.jetbrains.annotations.NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public xs3.InterfaceC83962c suggestPackagesV4(@org.jetbrains.annotations.NotNull java.lang.String r14, boolean r15, @org.jetbrains.annotations.NotNull ws3.InterfaceC80856x<java.util.List<com.expedia.bookings.data.SuggestionV4>> r16, @org.jetbrains.annotations.NotNull java.lang.String r17) {
        /*
            r13 = this;
            r12 = r16
            java.lang.String r0 = "query"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
            java.lang.String r0 = "observer"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            java.lang.String r0 = "packageType"
            r7 = r17
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "ta_hierarchy|consistent_display"
            r0.<init>(r2)
            boolean r2 = r13.isTypeAhead()
            if (r2 == 0) goto L2a
            java.lang.String r2 = "|nearby_airport"
            r0.append(r2)
            if (r15 == 0) goto L2a
            r2 = 991(0x3df, float:1.389E-42)
            goto L2c
        L2a:
            r2 = 863(0x35f, float:1.21E-42)
        L2c:
            java.lang.String r4 = r0.toString()
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r0)
            r10 = 160(0xa0, float:2.24E-43)
            r11 = 0
            java.lang.String r5 = "PACKAGES"
            r6 = 0
            r8 = 0
            java.lang.String r9 = "11996.1"
            r0 = r13
            r1 = r14
            r3 = r15
            ws3.q r1 = com.expedia.bookings.services.SuggestionV4Services.suggestV4$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            ws3.y r2 = r13.observeOn
            ws3.q r1 = r1.observeOn(r2)
            ws3.y r0 = r13.subscribeOn
            ws3.q r0 = r1.subscribeOn(r0)
            com.expedia.packages.search.PackagesSuggestionV4ServicesImpl$suggestPackagesV4$1<T, R> r1 = new zs3.InterfaceC88525o() { // from class: com.expedia.packages.search.PackagesSuggestionV4ServicesImpl.suggestPackagesV4.1
                static {
                    /*
                        com.expedia.packages.search.PackagesSuggestionV4ServicesImpl$suggestPackagesV4$1 r0 = new com.expedia.packages.search.PackagesSuggestionV4ServicesImpl$suggestPackagesV4$1
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:com.expedia.packages.search.PackagesSuggestionV4ServicesImpl$suggestPackagesV4$1<T, R>) com.expedia.packages.search.PackagesSuggestionV4ServicesImpl.suggestPackagesV4.1.INSTANCE com.expedia.packages.search.PackagesSuggestionV4ServicesImpl$suggestPackagesV4$1
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.packages.search.PackagesSuggestionV4ServicesImpl.C168561.<clinit>():void");
                }

                {
                    /*
                        r0 = this;
                        r0.<init>()
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.packages.search.PackagesSuggestionV4ServicesImpl.C168561.<init>():void");
                }

                @Override // zs3.InterfaceC88525o
                public /* bridge */ /* synthetic */ java.lang.Object apply(java.lang.Object r1) {
                    /*
                        r0 = this;
                        com.expedia.bookings.data.SuggestionV4Response r1 = (com.expedia.bookings.data.SuggestionV4Response) r1
                        java.util.List r0 = r0.apply(r1)
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.packages.search.PackagesSuggestionV4ServicesImpl.C168561.apply(java.lang.Object):java.lang.Object");
                }

                @Override // zs3.InterfaceC88525o
                public final java.util.List<com.expedia.bookings.data.SuggestionV4> apply(com.expedia.bookings.data.SuggestionV4Response r1) {
                    /*
                        r0 = this;
                        java.lang.String r0 = "response"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
                        java.util.List<com.expedia.bookings.data.SuggestionV4> r0 = r1.suggestions
                        if (r0 != 0) goto Ld
                        java.util.List r0 = kotlin.collections.C41063f.m123527n()
                    Ld:
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.packages.search.PackagesSuggestionV4ServicesImpl.C168561.apply(com.expedia.bookings.data.SuggestionV4Response):java.util.List");
                }
            }
            ws3.q r0 = r0.map(r1)
            java.lang.String r1 = "map(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            xs3.c r0 = com.expedia.bookings.extensions.ObservableExtensionsKt.subscribeObserver(r0, r12)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.packages.search.PackagesSuggestionV4ServicesImpl.suggestPackagesV4(java.lang.String, boolean, ws3.x, java.lang.String):xs3.c");
    }
}
