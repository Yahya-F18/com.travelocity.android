package com.expedia.bookings.growth.providers;

import android.net.Uri;
import aw3.C5609k0;
import aw3.InterfaceC5595d0;
import aw3.InterfaceC5605i0;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.socialshare.ShareParams;
import com.expedia.bookings.androidcommon.socialshare.StateShareParams;
import com.expedia.bookings.androidcommon.socialshare.data.ShareData;
import com.expedia.bookings.androidcommon.socialshare.providers.GrowthMobileProvider;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.ShareResponse;
import com.expedia.bookings.growth.utils.ShareLinkResolver;
import com.expedia.bookings.growth.utils.ShareRepo;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xv3.C84086k;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;

/* compiled from: GrowthMobileProviderImpl.kt */
@Metadata(m122959d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 >2\u00020\u0001:\u0001>B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ+\u0010\u0013\u001a\u00020\u00122\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J5\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00120\u00172\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010 \u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\"\u0010#R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010$R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010%R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010&R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010'R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020)0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010,\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u0010/\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0018\u00101\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R$\u00104\u001a\u0004\u0018\u0001038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u001a\u0010=\u001a\b\u0012\u0004\u0012\u00020)0:8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b;\u0010<¨\u0006?"}, m122960d2 = {"Lcom/expedia/bookings/growth/providers/GrowthMobileProviderImpl;", "Lcom/expedia/bookings/androidcommon/socialshare/providers/GrowthMobileProvider;", "Lcom/expedia/bookings/growth/utils/ShareRepo;", "shareRepoGrowthMobile", "Lcom/expedia/bookings/growth/utils/ShareLinkResolver;", "shareLinkHelper", "Lxv3/o0;", "coroutineScope", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "<init>", "(Lcom/expedia/bookings/growth/utils/ShareRepo;Lcom/expedia/bookings/growth/utils/ShareLinkResolver;Lxv3/o0;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;)V", "Lcom/expedia/bookings/androidcommon/socialshare/data/ShareData;", "screenData", "Lcom/expedia/bookings/data/ShareResponse;", "shareResponseReceive", "Landroid/net/Uri;", "uri", "", "onSuccess", "(Lcom/expedia/bookings/androidcommon/socialshare/data/ShareData;Lcom/expedia/bookings/data/ShareResponse;Landroid/net/Uri;)V", "", "pageName", "Lkotlin/Function1;", "createLinkCompletion", "(Lcom/expedia/bookings/data/ShareResponse;Ljava/lang/String;Landroid/net/Uri;)Lkotlin/jvm/functions/Function1;", GrowthMobileProviderImpl.MESSAGE, "deeplinkURL", "shareText", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "setShareData", "(Lcom/expedia/bookings/androidcommon/socialshare/data/ShareData;)V", "generateShareableLink", "(Landroid/net/Uri;)V", "onClear", "()V", "Lcom/expedia/bookings/growth/utils/ShareRepo;", "Lcom/expedia/bookings/growth/utils/ShareLinkResolver;", "Lxv3/o0;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "Law3/d0;", "Lcom/expedia/bookings/androidcommon/socialshare/StateShareParams;", "_growthMobileShareState", "Law3/d0;", "shareTxt", "Ljava/lang/String;", "", "shareMessage", "I", "shareData", "Lcom/expedia/bookings/androidcommon/socialshare/data/ShareData;", "Lxv3/b2;", "job", "Lxv3/b2;", "getJob", "()Lxv3/b2;", "setJob", "(Lxv3/b2;)V", "Law3/i0;", "getShareState", "()Law3/i0;", "shareState", "Companion", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class GrowthMobileProviderImpl implements GrowthMobileProvider {

    @NotNull
    public static final String DEEP_LINK_URL = "deeplinkurl";

    @NotNull
    public static final String MESSAGE = "message";

    @NotNull
    private final InterfaceC5595d0<StateShareParams> _growthMobileShareState;

    @NotNull
    private final InterfaceC84103o0 coroutineScope;
    private InterfaceC84046b2 job;
    private ShareData shareData;

    @NotNull
    private final ShareLinkResolver shareLinkHelper;
    private int shareMessage;

    @NotNull
    private final ShareRepo shareRepoGrowthMobile;

    @NotNull
    private String shareTxt;

    @NotNull
    private final StringSource stringSource;
    public static final int $stable = 8;

    /* compiled from: GrowthMobileProviderImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.growth.providers.GrowthMobileProviderImpl$generateShareableLink$1", m123675f = "GrowthMobileProviderImpl.kt", m123676l = {49, 49}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.growth.providers.GrowthMobileProviderImpl$generateShareableLink$1 */
    public static final class C112861 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Uri $uri;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C112861(Uri uri, Continuation<? super C112861> continuation) {
            super(2, continuation);
            this.$uri = uri;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GrowthMobileProviderImpl.this.new C112861(this.$uri, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x005a, code lost:
        
            if (((aw3.InterfaceC5604i) r7).collect(r4, r6) != r0) goto L19;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r6.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L26
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.m122984b(r7)
                goto L5d
            L12:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L1a:
                java.lang.Object r1 = r6.L$1
                android.net.Uri r1 = (android.net.Uri) r1
                java.lang.Object r3 = r6.L$0
                com.expedia.bookings.growth.providers.GrowthMobileProviderImpl r3 = (com.expedia.bookings.growth.providers.GrowthMobileProviderImpl) r3
                kotlin.ResultKt.m122984b(r7)
                goto L48
            L26:
                kotlin.ResultKt.m122984b(r7)
                com.expedia.bookings.growth.providers.GrowthMobileProviderImpl r7 = com.expedia.bookings.growth.providers.GrowthMobileProviderImpl.this
                com.expedia.bookings.androidcommon.socialshare.data.ShareData r7 = com.expedia.bookings.growth.providers.GrowthMobileProviderImpl.access$getShareData$p(r7)
                if (r7 == 0) goto L5d
                com.expedia.bookings.growth.providers.GrowthMobileProviderImpl r1 = com.expedia.bookings.growth.providers.GrowthMobileProviderImpl.this
                android.net.Uri r4 = r6.$uri
                com.expedia.bookings.growth.utils.ShareRepo r5 = com.expedia.bookings.growth.providers.GrowthMobileProviderImpl.access$getShareRepoGrowthMobile$p(r1)
                r6.L$0 = r1
                r6.L$1 = r4
                r6.label = r3
                java.lang.Object r7 = r5.fetch(r7, r6)
                if (r7 != r0) goto L46
                goto L5c
            L46:
                r3 = r1
                r1 = r4
            L48:
                aw3.i r7 = (aw3.InterfaceC5604i) r7
                com.expedia.bookings.growth.providers.GrowthMobileProviderImpl$generateShareableLink$1$1$1 r4 = new com.expedia.bookings.growth.providers.GrowthMobileProviderImpl$generateShareableLink$1$1$1
                r4.<init>()
                r1 = 0
                r6.L$0 = r1
                r6.L$1 = r1
                r6.label = r2
                java.lang.Object r6 = r7.collect(r4, r6)
                if (r6 != r0) goto L5d
            L5c:
                return r0
            L5d:
                kotlin.Unit r6 = kotlin.Unit.f159932a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.growth.providers.GrowthMobileProviderImpl.C112861.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C112861) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public GrowthMobileProviderImpl(@NotNull ShareRepo shareRepoGrowthMobile, @NotNull ShareLinkResolver shareLinkHelper, @NotNull InterfaceC84103o0 coroutineScope, @NotNull StringSource stringSource) {
        Intrinsics.checkNotNullParameter(shareRepoGrowthMobile, "shareRepoGrowthMobile");
        Intrinsics.checkNotNullParameter(shareLinkHelper, "shareLinkHelper");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        this.shareRepoGrowthMobile = shareRepoGrowthMobile;
        this.shareLinkHelper = shareLinkHelper;
        this.coroutineScope = coroutineScope;
        this.stringSource = stringSource;
        this._growthMobileShareState = C5609k0.m25715b(0, 0, null, 7, null);
        this.shareTxt = "";
        this.shareMessage = C9869R.string.growth_share_message_TEMPLATE;
    }

    private final Function1<String, Unit> createLinkCompletion(final ShareResponse shareResponseReceive, final String pageName, final Uri uri) {
        return new Function1() { // from class: com.expedia.bookings.growth.providers.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GrowthMobileProviderImpl.createLinkCompletion$lambda$0(this.f48410d, shareResponseReceive, pageName, uri, (String) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createLinkCompletion$lambda$0(GrowthMobileProviderImpl growthMobileProviderImpl, ShareResponse shareResponse, String str, Uri uri, String link) {
        Intrinsics.checkNotNullParameter(link, "link");
        growthMobileProviderImpl.shareTxt = growthMobileProviderImpl.shareText(shareResponse.getMessage(), link);
        C84086k.m264625d(growthMobileProviderImpl.coroutineScope, null, null, new GrowthMobileProviderImpl$createLinkCompletion$1$1(growthMobileProviderImpl, new ShareParams(shareResponse.getDeeplinkURL(), shareResponse.getTitle(), str, growthMobileProviderImpl.shareTxt, null), uri, null), 3, null);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onSuccess(ShareData screenData, ShareResponse shareResponseReceive, Uri uri) {
        String pageName = screenData != null ? screenData.getPageName() : null;
        if (pageName == null) {
            pageName = "";
        }
        this.shareLinkHelper.resolveLinkScreenDetector(shareResponseReceive, createLinkCompletion(shareResponseReceive, pageName, uri));
    }

    private final String shareText(String message, String deeplinkURL) {
        return this.stringSource.template(this.shareMessage).put(MESSAGE, message).put(DEEP_LINK_URL, deeplinkURL).format().toString();
    }

    @Override // com.expedia.bookings.androidcommon.socialshare.providers.GrowthMobileProvider
    public void generateShareableLink(Uri uri) {
        InterfaceC84046b2 interfaceC84046b2 = this.job;
        if (interfaceC84046b2 != null) {
            InterfaceC84046b2.a.m264439a(interfaceC84046b2, null, 1, null);
        }
        this.job = C84086k.m264625d(this.coroutineScope, null, null, new C112861(uri, null), 3, null);
    }

    public final InterfaceC84046b2 getJob() {
        return this.job;
    }

    @Override // com.expedia.bookings.androidcommon.socialshare.providers.GrowthMobileProvider
    @NotNull
    public InterfaceC5605i0<StateShareParams> getShareState() {
        return this._growthMobileShareState;
    }

    @Override // com.expedia.bookings.androidcommon.socialshare.providers.GrowthMobileProvider
    public void onClear() {
        InterfaceC84046b2 interfaceC84046b2 = this.job;
        if (interfaceC84046b2 != null) {
            InterfaceC84046b2.a.m264439a(interfaceC84046b2, null, 1, null);
        }
    }

    public final void setJob(InterfaceC84046b2 interfaceC84046b2) {
        this.job = interfaceC84046b2;
    }

    @Override // com.expedia.bookings.androidcommon.socialshare.providers.GrowthMobileProvider
    public void setShareData(@NotNull ShareData screenData) {
        Intrinsics.checkNotNullParameter(screenData, "screenData");
        this.shareData = screenData;
    }
}
