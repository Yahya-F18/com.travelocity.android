package kotlinx.coroutines.android;

import android.os.Looper;
import cw3.InterfaceC20900q;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import xv3.AbstractC84089k2;
import yv3.C86215d;
import yv3.C86218g;

/* compiled from: HandlerDispatcher.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0007\u001a\u00020\u00062\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, m122960d2 = {"Lkotlinx/coroutines/android/AndroidDispatcherFactory;", "Lcw3/q;", "<init>", "()V", "", "allFactories", "Lxv3/k2;", "createDispatcher", "(Ljava/util/List;)Lxv3/k2;", "", "hintOnError", "()Ljava/lang/String;", "", "getLoadPriority", "()I", "loadPriority", "kotlinx-coroutines-android"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes11.dex */
public final class AndroidDispatcherFactory implements InterfaceC20900q {
    @Override // cw3.InterfaceC20900q
    @NotNull
    public AbstractC84089k2 createDispatcher(@NotNull List<? extends InterfaceC20900q> allFactories) {
        Looper mainLooper = Looper.getMainLooper();
        if (mainLooper != null) {
            return new C86215d(C86218g.m270687d(mainLooper, true), null, 2, null);
        }
        throw new IllegalStateException("The main looper is not available");
    }

    @Override // cw3.InterfaceC20900q
    public int getLoadPriority() {
        return 1073741823;
    }

    @Override // cw3.InterfaceC20900q
    @NotNull
    public String hintOnError() {
        return "For tests Dispatchers.setMain from kotlinx-coroutines-test module can be used";
    }
}
