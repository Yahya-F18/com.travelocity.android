package rw3;

import kotlin.Metadata;
import nw3.InterfaceC56343d;
import org.jetbrains.annotations.NotNull;

/* compiled from: PluginHelperInterfaces.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\b\u0004\bg\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002J\u0019\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u0003H&¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u0003H\u0016¢\u0006\u0004\b\u0006\u0010\u0005¨\u0006\u0007"}, m122960d2 = {"Lrw3/n0;", "T", "Lnw3/d;", "", "childSerializers", "()[Lnw3/d;", "typeParametersSerializers", "kotlinx-serialization-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rw3.n0 */
/* loaded from: classes11.dex */
public interface InterfaceC66254n0<T> extends InterfaceC56343d<T> {

    /* compiled from: PluginHelperInterfaces.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rw3.n0$a */
    public static final class a {
        @NotNull
        /* renamed from: a */
        public static <T> InterfaceC56343d<?>[] m207785a(@NotNull InterfaceC66254n0<T> interfaceC66254n0) {
            return C66241k2.f265777a;
        }
    }

    @NotNull
    InterfaceC56343d<?>[] childSerializers();

    @NotNull
    InterfaceC56343d<?>[] typeParametersSerializers();
}
