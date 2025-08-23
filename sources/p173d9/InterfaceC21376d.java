package p173d9;

import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import java.io.Closeable;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import p058c9.InterfaceC7640g;

/* compiled from: SqlDriver.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0004\bf\u0018\u00002\u00060\u0001j\u0002`\u0002Jl\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\n\"\u0004\b\u0000\u0010\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\n0\b2\u0006\u0010\f\u001a\u00020\u00042\u001b\b\u0002\u0010\u0010\u001a\u0015\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\b¢\u0006\u0002\b\u000fH&¢\u0006\u0004\b\u0011\u0010\u0012JL\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00042\u001b\b\u0002\u0010\u0010\u001a\u0015\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\b¢\u0006\u0002\b\u000fH&¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\nH&¢\u0006\u0004\b\u0017\u0010\u0018J\u0011\u0010\u0019\u001a\u0004\u0018\u00010\u0016H&¢\u0006\u0004\b\u0019\u0010\u001aJ#\u0010\u001d\u001a\u00020\u000e2\u0012\u0010\u001c\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u001b\"\u00020\u0006H&¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Ld9/d;", "Ljava/io/Closeable;", "Lapp/cash/sqldelight/db/Closeable;", "R", "", ConditionArgument.JSON_PROPERTY_IDENTIFIER, "", "sql", "Lkotlin/Function1;", "Ld9/c;", "Ld9/b;", "mapper", "parameters", "Ld9/e;", "", "Lkotlin/ExtensionFunctionType;", "binders", "F", "(Ljava/lang/Integer;Ljava/lang/String;Lkotlin/jvm/functions/Function1;ILkotlin/jvm/functions/Function1;)Ld9/b;", "", "T0", "(Ljava/lang/Integer;Ljava/lang/String;ILkotlin/jvm/functions/Function1;)Ld9/b;", "Lc9/g$b;", "u0", "()Ld9/b;", "E", "()Lc9/g$b;", "", "queryKeys", "G0", "([Ljava/lang/String;)V", "runtime"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: d9.d */
/* loaded from: classes12.dex */
public interface InterfaceC21376d extends Closeable {

    /* compiled from: SqlDriver.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: d9.d$a */
    public static final class a {
        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: a */
        public static /* synthetic */ InterfaceC21374b m62753a(InterfaceC21376d interfaceC21376d, Integer num, String str, int i14, Function1 function1, int i15, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: execute");
            }
            if ((i15 & 8) != 0) {
                function1 = null;
            }
            return interfaceC21376d.mo62751T0(num, str, i14, function1);
        }

        /* renamed from: b */
        public static /* synthetic */ InterfaceC21374b m62754b(InterfaceC21376d interfaceC21376d, Integer num, String str, Function1 function1, int i14, Function1 function12, int i15, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: executeQuery");
            }
            if ((i15 & 16) != 0) {
                function12 = null;
            }
            return interfaceC21376d.mo62749F(num, str, function1, i14, function12);
        }
    }

    /* renamed from: E */
    InterfaceC7640g.b mo62748E();

    @NotNull
    /* renamed from: F */
    <R> InterfaceC21374b<R> mo62749F(Integer identifier, @NotNull String sql, @NotNull Function1<? super InterfaceC21375c, ? extends InterfaceC21374b<R>> mapper, int parameters, Function1<? super InterfaceC21377e, Unit> binders);

    /* renamed from: G0 */
    void mo62750G0(@NotNull String... queryKeys);

    @NotNull
    /* renamed from: T0 */
    InterfaceC21374b<Long> mo62751T0(Integer identifier, @NotNull String sql, int parameters, Function1<? super InterfaceC21377e, Unit> binders);

    @NotNull
    /* renamed from: u0 */
    InterfaceC21374b<InterfaceC7640g.b> mo62752u0();
}
