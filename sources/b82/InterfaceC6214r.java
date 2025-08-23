package b82;

import aw3.InterfaceC5625s0;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: GenericErrorProvider.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lb82/r;", "", "Law3/s0;", "Lb82/q;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Law3/s0;", "", "isGenericError", "", "b", "(Z)V", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: b82.r */
/* loaded from: classes19.dex */
public interface InterfaceC6214r {

    /* compiled from: GenericErrorProvider.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: b82.r$a */
    public static final class a {
        /* renamed from: a */
        public static /* synthetic */ void m27429a(InterfaceC6214r interfaceC6214r, boolean z14, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateErrorState");
            }
            if ((i14 & 1) != 0) {
                z14 = false;
            }
            interfaceC6214r.mo27428b(z14);
        }
    }

    @NotNull
    /* renamed from: a */
    InterfaceC5625s0<GenericError> mo27427a();

    /* renamed from: b */
    void mo27428b(boolean isGenericError);
}
