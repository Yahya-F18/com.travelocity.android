package xv3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.Closeable;
import kotlin.ExperimentalStdlibApi;
import kotlin.Metadata;
import kotlin.coroutines.AbstractCoroutineContextKey;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import xv3.AbstractC84116r1;

/* compiled from: Executors.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u0000 \u00072\u00020\u00012\u00020\u00022\u00060\u0003j\u0002`\u0004:\u0001\bB\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\t"}, m122960d2 = {"Lxv3/r1;", "Lxv3/k0;", "Ljava/io/Closeable;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "<init>", "()V", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xv3.r1 */
/* loaded from: classes11.dex */
public abstract class AbstractC84116r1 extends AbstractC84087k0 implements Closeable, AutoCloseable {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* compiled from: Executors.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"Lxv3/r1$a;", "Lkotlin/coroutines/AbstractCoroutineContextKey;", "Lxv3/k0;", "Lxv3/r1;", "<init>", "()V", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @ExperimentalStdlibApi
    /* renamed from: xv3.r1$a, reason: from kotlin metadata */
    public static final class Companion extends AbstractCoroutineContextKey<AbstractC84087k0, AbstractC84116r1> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: d */
        public static final AbstractC84116r1 m264730d(CoroutineContext.Element element) {
            if (element instanceof AbstractC84116r1) {
                return (AbstractC84116r1) element;
            }
            return null;
        }

        public Companion() {
            super(AbstractC84087k0.INSTANCE, new Function1() { // from class: xv3.q1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return AbstractC84116r1.Companion.m264730d((CoroutineContext.Element) obj);
                }
            });
        }
    }
}
