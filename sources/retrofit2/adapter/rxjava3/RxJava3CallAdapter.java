package retrofit2.adapter.rxjava3;

import java.lang.reflect.Type;
import retrofit2.CallAdapter;
import ws3.AbstractC80857y;

/* loaded from: classes11.dex */
final class RxJava3CallAdapter<R> implements CallAdapter<R, Object> {
    private final boolean isAsync;
    private final boolean isBody;
    private final boolean isCompletable;
    private final boolean isFlowable;
    private final boolean isMaybe;
    private final boolean isResult;
    private final boolean isSingle;
    private final Type responseType;
    private final AbstractC80857y scheduler;

    public RxJava3CallAdapter(Type type, AbstractC80857y abstractC80857y, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, boolean z24) {
        this.responseType = type;
        this.scheduler = abstractC80857y;
        this.isAsync = z14;
        this.isResult = z15;
        this.isBody = z16;
        this.isFlowable = z17;
        this.isSingle = z18;
        this.isMaybe = z19;
        this.isCompletable = z24;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0037  */
    @Override // retrofit2.CallAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object adapt(retrofit2.Call<R> r2) {
        /*
            r1 = this;
            boolean r0 = r1.isAsync
            if (r0 == 0) goto La
            retrofit2.adapter.rxjava3.CallEnqueueObservable r0 = new retrofit2.adapter.rxjava3.CallEnqueueObservable
            r0.<init>(r2)
            goto Lf
        La:
            retrofit2.adapter.rxjava3.CallExecuteObservable r0 = new retrofit2.adapter.rxjava3.CallExecuteObservable
            r0.<init>(r2)
        Lf:
            boolean r2 = r1.isResult
            if (r2 == 0) goto L1a
            retrofit2.adapter.rxjava3.ResultObservable r2 = new retrofit2.adapter.rxjava3.ResultObservable
            r2.<init>(r0)
        L18:
            r0 = r2
            goto L24
        L1a:
            boolean r2 = r1.isBody
            if (r2 == 0) goto L24
            retrofit2.adapter.rxjava3.BodyObservable r2 = new retrofit2.adapter.rxjava3.BodyObservable
            r2.<init>(r0)
            goto L18
        L24:
            ws3.y r2 = r1.scheduler
            if (r2 == 0) goto L2c
            ws3.q r0 = r0.subscribeOn(r2)
        L2c:
            boolean r2 = r1.isFlowable
            if (r2 == 0) goto L37
            ws3.a r1 = ws3.EnumC80831a.LATEST
            ws3.f r1 = r0.toFlowable(r1)
            return r1
        L37:
            boolean r2 = r1.isSingle
            if (r2 == 0) goto L40
            ws3.z r1 = r0.singleOrError()
            return r1
        L40:
            boolean r2 = r1.isMaybe
            if (r2 == 0) goto L49
            ws3.j r1 = r0.singleElement()
            return r1
        L49:
            boolean r1 = r1.isCompletable
            if (r1 == 0) goto L52
            ws3.b r1 = r0.ignoreElements()
            return r1
        L52:
            ws3.q r1 = tt3.C74134a.m233751p(r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: retrofit2.adapter.rxjava3.RxJava3CallAdapter.adapt(retrofit2.Call):java.lang.Object");
    }

    @Override // retrofit2.CallAdapter
    public Type responseType() {
        return this.responseType;
    }
}
