package io.branch.referral;

import android.content.Context;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* compiled from: BranchQRCodeCache.java */
/* renamed from: io.branch.referral.m */
/* loaded from: classes11.dex */
public class C35142m {

    /* renamed from: b */
    public final Context f133828b;

    /* renamed from: c */
    public ConcurrentHashMap<JSONObject, byte[]> f133829c = new ConcurrentHashMap<>();

    /* renamed from: a */
    public final AbstractC35143m0 f133827a = new a();

    /* compiled from: BranchQRCodeCache.java */
    /* renamed from: io.branch.referral.m$a */
    public class a extends AbstractC35143m0 {
        public a() {
        }
    }

    public C35142m(Context context) {
        this.f133828b = context;
    }
}
