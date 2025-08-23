package r72;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import uz2.AbstractC76863d;

/* compiled from: EGResponseMapper.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bf\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003J\u001b\u0010\u0005\u001a\u0004\u0018\u00018\u00012\b\u0010\u0004\u001a\u0004\u0018\u00018\u0000H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lr72/b;", "REMOTE", "LOCAL", "", "remote", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Object;)Ljava/lang/Object;", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: r72.b */
/* loaded from: classes19.dex */
public interface InterfaceC63813b<REMOTE, LOCAL> {

    /* compiled from: EGResponseMapper.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: r72.b$a */
    public static final class a {
        /* JADX WARN: Multi-variable type inference failed */
        @NotNull
        /* renamed from: a */
        public static <REMOTE, LOCAL> AbstractC76863d<LOCAL> m198562a(@NotNull InterfaceC63813b<REMOTE, LOCAL> interfaceC63813b, @NotNull AbstractC76863d<? extends REMOTE> egResult) {
            Intrinsics.checkNotNullParameter(egResult, "egResult");
            if (egResult instanceof AbstractC76863d.Error) {
                AbstractC76863d.Error error = (AbstractC76863d.Error) egResult;
                return new AbstractC76863d.Error(interfaceC63813b.mo28671a(error.mo240752a()), error.getThrowable(), error.m240754c(), error.m240755d(), error.mo240753b());
            }
            if (egResult instanceof AbstractC76863d.Loading) {
                AbstractC76863d.Loading loading = (AbstractC76863d.Loading) egResult;
                return new AbstractC76863d.Loading(interfaceC63813b.mo28671a(loading.mo240752a()), loading.m240757c());
            }
            if (!(egResult instanceof AbstractC76863d.Success)) {
                throw new NoWhenBranchMatchedException();
            }
            AbstractC76863d.Success success = (AbstractC76863d.Success) egResult;
            return new AbstractC76863d.Success(interfaceC63813b.mo28671a(success.mo240752a()), success.getCached(), success.m240760e(), success.m240759d(), success.mo240753b());
        }
    }

    /* renamed from: a */
    LOCAL mo28671a(REMOTE remote);
}
