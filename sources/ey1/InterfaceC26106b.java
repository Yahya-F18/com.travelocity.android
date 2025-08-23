package ey1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import uz2.AbstractC76863d;

/* compiled from: EGResponseMapper.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003J\u001b\u0010\u0005\u001a\u0004\u0018\u00018\u00012\b\u0010\u0004\u001a\u0004\u0018\u00018\u0000H&¢\u0006\u0004\b\u0005\u0010\u0006J%\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00010\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Ley1/b;", "REMOTE", "LOCAL", "", "remote", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Object;)Ljava/lang/Object;", "Luz2/d;", "egResult", "b", "(Luz2/d;)Luz2/d;", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ey1.b */
/* loaded from: classes18.dex */
public interface InterfaceC26106b<REMOTE, LOCAL> {

    /* compiled from: EGResponseMapper.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ey1.b$a */
    public static final class a {
        /* JADX WARN: Multi-variable type inference failed */
        @NotNull
        /* renamed from: a */
        public static <REMOTE, LOCAL> AbstractC76863d<LOCAL> m77405a(@NotNull InterfaceC26106b<REMOTE, LOCAL> interfaceC26106b, @NotNull AbstractC76863d<? extends REMOTE> egResult) {
            Intrinsics.checkNotNullParameter(egResult, "egResult");
            if (egResult instanceof AbstractC76863d.Error) {
                AbstractC76863d.Error error = (AbstractC76863d.Error) egResult;
                return new AbstractC76863d.Error(interfaceC26106b.mo77403a(error.mo240752a()), error.getThrowable(), error.m240754c(), error.m240755d(), error.mo240753b());
            }
            if (egResult instanceof AbstractC76863d.Loading) {
                AbstractC76863d.Loading loading = (AbstractC76863d.Loading) egResult;
                return new AbstractC76863d.Loading(interfaceC26106b.mo77403a(loading.mo240752a()), loading.m240757c());
            }
            if (!(egResult instanceof AbstractC76863d.Success)) {
                throw new NoWhenBranchMatchedException();
            }
            AbstractC76863d.Success success = (AbstractC76863d.Success) egResult;
            return new AbstractC76863d.Success(interfaceC26106b.mo77403a(success.mo240752a()), success.getCached(), success.m240760e(), success.m240759d(), success.mo240753b());
        }
    }

    /* renamed from: a */
    LOCAL mo77403a(REMOTE remote);

    @NotNull
    /* renamed from: b */
    AbstractC76863d<LOCAL> mo77404b(@NotNull AbstractC76863d<? extends REMOTE> egResult);
}
