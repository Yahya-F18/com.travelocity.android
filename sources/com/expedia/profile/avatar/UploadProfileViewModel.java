package com.expedia.profile.avatar;

import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import com.expedia.bookings.androidcommon.cookiemanagement.EGCookieHandler;
import com.expedia.bookings.androidcommon.cookiemanagement.util.SetCookieHeaderBuilder;
import com.expedia.bookings.androidcommon.utils.retrofitPostCall.BaseUrlUpdater;
import com.expedia.bookings.androidcommon.utils.retrofitPostCall.UploadProfileServiceImpl;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.profile.dashboard.UniversalProfileContextProvider;
import du3.C23268a;
import java.util.Locale;
import kotlin.C61262k;
import kotlin.EnumC61335y2;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.ContextInput;
import md0.UniversalProfileContextInput;
import org.jetbrains.annotations.NotNull;
import xv3.AbstractC84087k0;
import xv3.C84060e1;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: UploadProfileViewModel.kt */
@Metadata(m122959d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001BM\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\n\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0015J9\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u00132\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u0013¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010!\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u0013¢\u0006\u0004\b!\u0010\"R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010#R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010$R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010%R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010&R\u0014\u0010\f\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010&R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010'R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010(R\u0017\u0010*\u001a\u00020)8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0013\u00101\u001a\u0004\u0018\u00010.8F¢\u0006\u0006\u001a\u0004\b/\u00100¨\u00062"}, m122960d2 = {"Lcom/expedia/profile/avatar/UploadProfileViewModel;", "Landroidx/lifecycle/d1;", "Lcom/expedia/bookings/androidcommon/utils/retrofitPostCall/UploadProfileServiceImpl;", "uploadProfileServiceImpl", "Lcom/expedia/bookings/androidcommon/utils/retrofitPostCall/BaseUrlUpdater;", "baseUrlUpdater", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "contextInputProvider", "Lcom/expedia/profile/dashboard/UniversalProfileContextProvider;", "upContextProvider", "Lxv3/k0;", "ioDispatcher", "mainDispatcher", "Lcom/expedia/bookings/androidcommon/cookiemanagement/EGCookieHandler;", "egCookieHandler", "Lcom/expedia/bookings/androidcommon/cookiemanagement/util/SetCookieHeaderBuilder;", "setCookieHeaderBuilder", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/retrofitPostCall/UploadProfileServiceImpl;Lcom/expedia/bookings/androidcommon/utils/retrofitPostCall/BaseUrlUpdater;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;Lcom/expedia/profile/dashboard/UniversalProfileContextProvider;Lxv3/k0;Lxv3/k0;Lcom/expedia/bookings/androidcommon/cookiemanagement/EGCookieHandler;Lcom/expedia/bookings/androidcommon/cookiemanagement/util/SetCookieHeaderBuilder;)V", "", "getSessionToken", "()Ljava/lang/String;", "getLocal", "category", "filePath", "md5Hash", "Lpw1/k;", "addOrChangeProfilePicViewModel", "uploadUrl", "", "saveAvatar", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lpw1/k;Ljava/lang/String;)V", "newBaseUrl", "updateBaseUrl", "(Ljava/lang/String;)V", "Lcom/expedia/bookings/androidcommon/utils/retrofitPostCall/UploadProfileServiceImpl;", "Lcom/expedia/bookings/androidcommon/utils/retrofitPostCall/BaseUrlUpdater;", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "Lxv3/k0;", "Lcom/expedia/bookings/androidcommon/cookiemanagement/EGCookieHandler;", "Lcom/expedia/bookings/androidcommon/cookiemanagement/util/SetCookieHeaderBuilder;", "Lmd0/qu4;", "universalProfileContext", "Lmd0/qu4;", "getUniversalProfileContext", "()Lmd0/qu4;", "Lmd0/u40;", "getContext", "()Lmd0/u40;", "context", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class UploadProfileViewModel extends AbstractC4086d1 {
    public static final int $stable = 8;

    @NotNull
    private final BaseUrlUpdater baseUrlUpdater;

    @NotNull
    private final BexApiContextInputProvider contextInputProvider;

    @NotNull
    private final EGCookieHandler egCookieHandler;

    @NotNull
    private final AbstractC84087k0 ioDispatcher;

    @NotNull
    private final AbstractC84087k0 mainDispatcher;

    @NotNull
    private final SetCookieHeaderBuilder setCookieHeaderBuilder;

    @NotNull
    private final UniversalProfileContextInput universalProfileContext;

    @NotNull
    private final UploadProfileServiceImpl uploadProfileServiceImpl;

    /* compiled from: UploadProfileViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.profile.avatar.UploadProfileViewModel$saveAvatar$1", m123675f = "UploadProfileViewModel.kt", m123676l = {50, 57, 59}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.profile.avatar.UploadProfileViewModel$saveAvatar$1 */
    public static final class C175361 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ C61262k $addOrChangeProfilePicViewModel;
        final /* synthetic */ String $category;
        final /* synthetic */ String $filePath;
        final /* synthetic */ String $md5Hash;
        final /* synthetic */ String $uploadUrl;
        int label;

        /* compiled from: UploadProfileViewModel.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.expedia.profile.avatar.UploadProfileViewModel$saveAvatar$1$1", m123675f = "UploadProfileViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: com.expedia.profile.avatar.UploadProfileViewModel$saveAvatar$1$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
            final /* synthetic */ C61262k $addOrChangeProfilePicViewModel;
            final /* synthetic */ Object $result;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(Object obj, C61262k c61262k, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$result = obj;
                this.$addOrChangeProfilePicViewModel = c61262k;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.$result, this.$addOrChangeProfilePicViewModel, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C23268a.m68194g();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                if (Result.m122980h(this.$result)) {
                    this.$addOrChangeProfilePicViewModel.m191285d4(EnumC61335y2.f243910e);
                } else {
                    this.$addOrChangeProfilePicViewModel.m191285d4(EnumC61335y2.f243911f);
                }
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C175361(String str, String str2, String str3, String str4, C61262k c61262k, Continuation<? super C175361> continuation) {
            super(2, continuation);
            this.$md5Hash = str;
            this.$filePath = str2;
            this.$uploadUrl = str3;
            this.$category = str4;
            this.$addOrChangeProfilePicViewModel = c61262k;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UploadProfileViewModel.this.new C175361(this.$md5Hash, this.$filePath, this.$uploadUrl, this.$category, this.$addOrChangeProfilePicViewModel, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:21:0x0082, code lost:
        
            if (xv3.C84078i.m264606g(r11, r1, r10) == r0) goto L22;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                r11 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r11.label
                r2 = 3
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L29
                if (r1 == r4) goto L1e
                if (r1 == r3) goto L1e
                if (r1 != r2) goto L16
                kotlin.ResultKt.m122984b(r12)
                goto L85
            L16:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r12)
                throw r11
            L1e:
                kotlin.ResultKt.m122984b(r12)
                kotlin.Result r12 = (kotlin.Result) r12
                java.lang.Object r12 = r12.getValue()
                r10 = r11
                goto L6e
            L29:
                kotlin.ResultKt.m122984b(r12)
                com.expedia.profile.avatar.UploadProfileViewModel r12 = com.expedia.profile.avatar.UploadProfileViewModel.this
                java.lang.String r8 = com.expedia.profile.avatar.UploadProfileViewModel.access$getSessionToken(r12)
                java.lang.String r12 = r11.$md5Hash
                if (r12 == 0) goto L54
                com.expedia.profile.avatar.UploadProfileViewModel r12 = com.expedia.profile.avatar.UploadProfileViewModel.this
                com.expedia.bookings.androidcommon.utils.retrofitPostCall.UploadProfileServiceImpl r5 = com.expedia.profile.avatar.UploadProfileViewModel.access$getUploadProfileServiceImpl$p(r12)
                com.expedia.profile.avatar.UploadProfileViewModel r12 = com.expedia.profile.avatar.UploadProfileViewModel.this
                java.lang.String r7 = com.expedia.profile.avatar.UploadProfileViewModel.access$getLocal(r12)
                java.lang.String r6 = r11.$filePath
                java.lang.String r8 = r11.$md5Hash
                java.lang.String r9 = r11.$uploadUrl
                r11.label = r4
                r10 = r11
                java.lang.Object r11 = r5.mo279875uploadImageToS3yxL6bBk(r6, r7, r8, r9, r10)
                if (r11 != r0) goto L52
                goto L84
            L52:
                r12 = r11
                goto L6e
            L54:
                r10 = r11
                com.expedia.profile.avatar.UploadProfileViewModel r11 = com.expedia.profile.avatar.UploadProfileViewModel.this
                com.expedia.bookings.androidcommon.utils.retrofitPostCall.UploadProfileServiceImpl r5 = com.expedia.profile.avatar.UploadProfileViewModel.access$getUploadProfileServiceImpl$p(r11)
                java.lang.String r6 = r10.$category
                java.lang.String r7 = r10.$filePath
                com.expedia.profile.avatar.UploadProfileViewModel r11 = com.expedia.profile.avatar.UploadProfileViewModel.this
                java.lang.String r9 = com.expedia.profile.avatar.UploadProfileViewModel.access$getLocal(r11)
                r10.label = r3
                java.lang.Object r12 = r5.mo279874uploadImageyxL6bBk(r6, r7, r8, r9, r10)
                if (r12 != r0) goto L6e
                goto L84
            L6e:
                com.expedia.profile.avatar.UploadProfileViewModel r11 = com.expedia.profile.avatar.UploadProfileViewModel.this
                xv3.k0 r11 = com.expedia.profile.avatar.UploadProfileViewModel.access$getMainDispatcher$p(r11)
                com.expedia.profile.avatar.UploadProfileViewModel$saveAvatar$1$1 r1 = new com.expedia.profile.avatar.UploadProfileViewModel$saveAvatar$1$1
                pw1.k r3 = r10.$addOrChangeProfilePicViewModel
                r4 = 0
                r1.<init>(r12, r3, r4)
                r10.label = r2
                java.lang.Object r11 = xv3.C84078i.m264606g(r11, r1, r10)
                if (r11 != r0) goto L85
            L84:
                return r0
            L85:
                kotlin.Unit r11 = kotlin.Unit.f159932a
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: com.expedia.profile.avatar.UploadProfileViewModel.C175361.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C175361) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public /* synthetic */ UploadProfileViewModel(UploadProfileServiceImpl uploadProfileServiceImpl, BaseUrlUpdater baseUrlUpdater, BexApiContextInputProvider bexApiContextInputProvider, UniversalProfileContextProvider universalProfileContextProvider, AbstractC84087k0 abstractC84087k0, AbstractC84087k0 abstractC84087k02, EGCookieHandler eGCookieHandler, SetCookieHeaderBuilder setCookieHeaderBuilder, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(uploadProfileServiceImpl, baseUrlUpdater, bexApiContextInputProvider, universalProfileContextProvider, (i14 & 16) != 0 ? C84060e1.m264495b() : abstractC84087k0, (i14 & 32) != 0 ? C84060e1.m264496c() : abstractC84087k02, eGCookieHandler, setCookieHeaderBuilder);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getLocal() {
        Locale locale = Locale.getDefault();
        return locale.getLanguage() + "_" + locale.getCountry();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getSessionToken() {
        return this.setCookieHeaderBuilder.buildSetCookieHeaderValue(this.egCookieHandler.getCookie("EG_SESSIONTOKEN"));
    }

    public static /* synthetic */ void saveAvatar$default(UploadProfileViewModel uploadProfileViewModel, String str, String str2, String str3, C61262k c61262k, String str4, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            str3 = null;
        }
        uploadProfileViewModel.saveAvatar(str, str2, str3, c61262k, str4);
    }

    public final ContextInput getContext() {
        return this.contextInputProvider.getContextInput();
    }

    @NotNull
    public final UniversalProfileContextInput getUniversalProfileContext() {
        return this.universalProfileContext;
    }

    public final void saveAvatar(@NotNull String category, @NotNull String filePath, String md5Hash, @NotNull C61262k addOrChangeProfilePicViewModel, @NotNull String uploadUrl) {
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(addOrChangeProfilePicViewModel, "addOrChangeProfilePicViewModel");
        Intrinsics.checkNotNullParameter(uploadUrl, "uploadUrl");
        C84086k.m264625d(C4089e1.m18680a(this), this.ioDispatcher, null, new C175361(md5Hash, filePath, uploadUrl, category, addOrChangeProfilePicViewModel, null), 2, null);
    }

    public final void updateBaseUrl(@NotNull String newBaseUrl) {
        Intrinsics.checkNotNullParameter(newBaseUrl, "newBaseUrl");
        this.baseUrlUpdater.updateBaseUrl(newBaseUrl);
    }

    public UploadProfileViewModel(@NotNull UploadProfileServiceImpl uploadProfileServiceImpl, @NotNull BaseUrlUpdater baseUrlUpdater, @NotNull BexApiContextInputProvider contextInputProvider, @NotNull UniversalProfileContextProvider upContextProvider, @NotNull AbstractC84087k0 ioDispatcher, @NotNull AbstractC84087k0 mainDispatcher, @NotNull EGCookieHandler egCookieHandler, @NotNull SetCookieHeaderBuilder setCookieHeaderBuilder) {
        Intrinsics.checkNotNullParameter(uploadProfileServiceImpl, "uploadProfileServiceImpl");
        Intrinsics.checkNotNullParameter(baseUrlUpdater, "baseUrlUpdater");
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        Intrinsics.checkNotNullParameter(upContextProvider, "upContextProvider");
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        Intrinsics.checkNotNullParameter(egCookieHandler, "egCookieHandler");
        Intrinsics.checkNotNullParameter(setCookieHeaderBuilder, "setCookieHeaderBuilder");
        this.uploadProfileServiceImpl = uploadProfileServiceImpl;
        this.baseUrlUpdater = baseUrlUpdater;
        this.contextInputProvider = contextInputProvider;
        this.ioDispatcher = ioDispatcher;
        this.mainDispatcher = mainDispatcher;
        this.egCookieHandler = egCookieHandler;
        this.setCookieHeaderBuilder = setCookieHeaderBuilder;
        this.universalProfileContext = upContextProvider.getContextInput();
    }
}
