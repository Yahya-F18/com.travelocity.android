package zv3;

import au3.C5427b;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import cw3.C20905v;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.internal.UndeliveredElementException;
import org.jetbrains.annotations.NotNull;
import zv3.C88752k;

/* compiled from: ConflatedBufferedChannel.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B;\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\"\b\u0002\u0010\n\u001a\u001c\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007j\n\u0012\u0004\u0012\u00028\u0000\u0018\u0001`\t¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\b0\u00102\u0006\u0010\r\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J%\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\b0\u00102\u0006\u0010\r\u001a\u00028\u00002\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J%\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\b0\u00102\u0006\u0010\r\u001a\u00028\u00002\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0017\u0010\u0016R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001e\u001a\u00020\u00138TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, m122960d2 = {"Lzv3/q;", "E", "Lzv3/e;", "", "capacity", "Lzv3/a;", "onBufferOverflow", "Lkotlin/Function1;", "", "Lkotlinx/coroutines/internal/OnUndeliveredElement;", "onUndeliveredElement", "<init>", "(ILzv3/a;Lkotlin/jvm/functions/Function1;)V", ModuleResponse.JSON_PROPERTY_ELEMENT, "t", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lzv3/k;", "j", "(Ljava/lang/Object;)Ljava/lang/Object;", "", "isSendOp", "x1", "(Ljava/lang/Object;Z)Ljava/lang/Object;", "w1", "p", "I", "q", "Lzv3/a;", "B0", "()Z", "isConflatedDropOldest", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: zv3.q */
/* loaded from: classes11.dex */
public class C88758q<E> extends C88746e<E> {

    /* renamed from: p, reason: from kotlin metadata */
    public final int capacity;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final EnumC88742a onBufferOverflow;

    public C88758q(int i14, @NotNull EnumC88742a enumC88742a, Function1<? super E, Unit> function1) {
        super(i14, function1);
        this.capacity = i14;
        this.onBufferOverflow = enumC88742a;
        if (enumC88742a == EnumC88742a.f367004d) {
            throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + Reflection.m123839c(C88746e.class).mo123794y() + " instead").toString());
        }
        if (i14 >= 1) {
            return;
        }
        throw new IllegalArgumentException(("Buffered channel capacity must be at least 1, but " + i14 + " was specified").toString());
    }

    /* renamed from: v1 */
    public static /* synthetic */ <E> Object m278958v1(C88758q<E> c88758q, E e14, Continuation<? super Unit> continuation) throws Throwable {
        UndeliveredElementException undeliveredElementExceptionM61170c;
        Object objM278960x1 = c88758q.m278960x1(e14, true);
        if (!(objM278960x1 instanceof C88752k.Closed)) {
            return Unit.f159932a;
        }
        C88752k.m278931e(objM278960x1);
        Function1<E, Unit> function1 = c88758q.onUndeliveredElement;
        if (function1 == null || (undeliveredElementExceptionM61170c = C20905v.m61170c(function1, e14, null, 2, null)) == null) {
            throw c88758q.m278859n0();
        }
        C5427b.m25156a(undeliveredElementExceptionM61170c, c88758q.m278859n0());
        throw undeliveredElementExceptionM61170c;
    }

    @Override // zv3.C88746e
    /* renamed from: B0 */
    public boolean mo278801B0() {
        return this.onBufferOverflow == EnumC88742a.f367005e;
    }

    @Override // zv3.C88746e, zv3.InterfaceC88764w
    @NotNull
    /* renamed from: j */
    public Object mo136338j(E element) {
        return m278960x1(element, false);
    }

    @Override // zv3.C88746e, zv3.InterfaceC88764w
    /* renamed from: t */
    public Object mo136340t(E e14, @NotNull Continuation<? super Unit> continuation) {
        return m278958v1(this, e14, continuation);
    }

    /* renamed from: w1 */
    public final Object m278959w1(E element, boolean isSendOp) {
        Function1<E, Unit> function1;
        UndeliveredElementException undeliveredElementExceptionM61170c;
        Object objMo136338j = super.mo136338j(element);
        if (C88752k.m278935i(objMo136338j) || C88752k.m278934h(objMo136338j)) {
            return objMo136338j;
        }
        if (!isSendOp || (function1 = this.onUndeliveredElement) == null || (undeliveredElementExceptionM61170c = C20905v.m61170c(function1, element, null, 2, null)) == null) {
            return C88752k.INSTANCE.m278940c(Unit.f159932a);
        }
        throw undeliveredElementExceptionM61170c;
    }

    /* renamed from: x1 */
    public final Object m278960x1(E element, boolean isSendOp) {
        return this.onBufferOverflow == EnumC88742a.f367006f ? m278959w1(element, isSendOp) : m278855l1(element);
    }
}
