package p610t4;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.work.AbstractC4942j0;
import androidx.work.AbstractC4956u;
import androidx.work.WorkerParameters;
import java.util.Map;
import xt3.InterfaceC83974a;

/* compiled from: HiltWorkerFactory.java */
/* renamed from: t4.a */
/* loaded from: classes.dex */
public final class C71609a extends AbstractC4942j0 {

    /* renamed from: a */
    public final Map<String, InterfaceC83974a<InterfaceC71610b<? extends AbstractC4956u>>> f286988a;

    public C71609a(@NonNull Map<String, InterfaceC83974a<InterfaceC71610b<? extends AbstractC4956u>>> map) {
        this.f286988a = map;
    }

    @Override // androidx.work.AbstractC4942j0
    public AbstractC4956u createWorker(@NonNull Context context, @NonNull String str, @NonNull WorkerParameters workerParameters) {
        InterfaceC83974a<InterfaceC71610b<? extends AbstractC4956u>> interfaceC83974a = this.f286988a.get(str);
        if (interfaceC83974a == null) {
            return null;
        }
        return interfaceC83974a.get().create(context, workerParameters);
    }
}
