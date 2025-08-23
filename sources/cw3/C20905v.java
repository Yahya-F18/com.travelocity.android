package cw3;

import au3.C5427b;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.internal.UndeliveredElementException;
import org.jetbrains.annotations.NotNull;
import xv3.C84095m0;

/* compiled from: OnUndeliveredElement.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aE\u0010\u0007\u001a\u0004\u0018\u00010\u0005\"\u0004\b\u0000\u0010\u0000*\u0018\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00028\u0000`\u00032\u0006\u0010\u0004\u001a\u00028\u00002\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a?\u0010\u000b\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u0018\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00028\u0000`\u00032\u0006\u0010\u0004\u001a\u00028\u00002\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\u000b\u0010\f**\b\u0000\u0010\r\u001a\u0004\b\u0000\u0010\u0000\"\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00020\u00012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u000e"}, m122960d2 = {"E", "Lkotlin/Function1;", "", "Lkotlinx/coroutines/internal/OnUndeliveredElement;", ModuleResponse.JSON_PROPERTY_ELEMENT, "Lkotlinx/coroutines/internal/UndeliveredElementException;", "undeliveredElementException", "b", "(Lkotlin/jvm/functions/Function1;Ljava/lang/Object;Lkotlinx/coroutines/internal/UndeliveredElementException;)Lkotlinx/coroutines/internal/UndeliveredElementException;", "Lkotlin/coroutines/CoroutineContext;", "context", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/jvm/functions/Function1;Ljava/lang/Object;Lkotlin/coroutines/CoroutineContext;)V", "OnUndeliveredElement", "kotlinx-coroutines-core"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: cw3.v */
/* loaded from: classes11.dex */
public final class C20905v {
    /* renamed from: a */
    public static final <E> void m61168a(@NotNull Function1<? super E, Unit> function1, E e14, @NotNull CoroutineContext coroutineContext) {
        UndeliveredElementException undeliveredElementExceptionM61169b = m61169b(function1, e14, null);
        if (undeliveredElementExceptionM61169b != null) {
            C84095m0.m264670a(coroutineContext, undeliveredElementExceptionM61169b);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static final <E> UndeliveredElementException m61169b(@NotNull Function1<? super E, Unit> function1, E e14, UndeliveredElementException undeliveredElementException) {
        try {
            function1.invoke(e14);
            return undeliveredElementException;
        } catch (Throwable th4) {
            if (undeliveredElementException != null && undeliveredElementException.getCause() != th4) {
                C5427b.m25156a(undeliveredElementException, th4);
                return undeliveredElementException;
            }
            return new UndeliveredElementException("Exception in undelivered element handler for " + e14, th4);
        }
    }

    /* renamed from: c */
    public static /* synthetic */ UndeliveredElementException m61170c(Function1 function1, Object obj, UndeliveredElementException undeliveredElementException, int i14, Object obj2) {
        if ((i14 & 2) != 0) {
            undeliveredElementException = null;
        }
        return m61169b(function1, obj, undeliveredElementException);
    }
}
