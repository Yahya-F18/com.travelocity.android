package com.expedia.profile.personalinfo;

import aw3.InterfaceC5604i;
import com.expedia.bookings.platformfeatures.result.EGResult;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProfilePageLoader.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, m122960d2 = {"Lcom/expedia/profile/personalinfo/ProfilePageLoader;", "Lcom/expedia/profile/personalinfo/PageLoader;", "fragmentSource", "Lcom/expedia/profile/personalinfo/GQLFragmentSource;", "fragmentCollector", "Lcom/expedia/profile/personalinfo/GQLFragmentCollector;", "<init>", "(Lcom/expedia/profile/personalinfo/GQLFragmentSource;Lcom/expedia/profile/personalinfo/GQLFragmentCollector;)V", "load", "", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class ProfilePageLoader implements PageLoader {
    public static final int $stable = 0;

    @NotNull
    private final GQLFragmentCollector fragmentCollector;

    @NotNull
    private final GQLFragmentSource fragmentSource;

    /* compiled from: ProfilePageLoader.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Law3/i;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lma/m0;", "<anonymous>", "()Law3/i;"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.profile.personalinfo.ProfilePageLoader$load$1", m123675f = "ProfilePageLoader.kt", m123676l = {10}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.profile.personalinfo.ProfilePageLoader$load$1 */
    public static final class C177151 extends SuspendLambda implements Function1<Continuation<? super InterfaceC5604i<? extends EGResult<? extends InterfaceC46486m0>>>, Object> {
        int label;

        public C177151(Continuation<? super C177151> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return ProfilePageLoader.this.new C177151(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 != 0) {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                return obj;
            }
            ResultKt.m122984b(obj);
            GQLFragmentSource gQLFragmentSource = ProfilePageLoader.this.fragmentSource;
            this.label = 1;
            Object objFetchData = gQLFragmentSource.fetchData(this);
            return objFetchData == objM68194g ? objM68194g : objFetchData;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super InterfaceC5604i<? extends EGResult<? extends InterfaceC46486m0>>> continuation) {
            return ((C177151) create(continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public ProfilePageLoader(@NotNull GQLFragmentSource fragmentSource, @NotNull GQLFragmentCollector fragmentCollector) {
        Intrinsics.checkNotNullParameter(fragmentSource, "fragmentSource");
        Intrinsics.checkNotNullParameter(fragmentCollector, "fragmentCollector");
        this.fragmentSource = fragmentSource;
        this.fragmentCollector = fragmentCollector;
    }

    @Override // com.expedia.profile.personalinfo.PageLoader
    public void load() {
        this.fragmentCollector.collect(new C177151(null));
    }
}
