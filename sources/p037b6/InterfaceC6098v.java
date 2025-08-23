package p037b6;

import android.net.Uri;
import java.util.List;
import java.util.Map;
import p664v6.InterfaceC77309r;

/* compiled from: ExtractorsFactory.java */
/* renamed from: b6.v */
/* loaded from: classes12.dex */
public interface InterfaceC6098v {

    /* renamed from: a */
    public static final InterfaceC6098v f31912a = new InterfaceC6098v() { // from class: b6.u
        @Override // p037b6.InterfaceC6098v
        /* renamed from: d */
        public final InterfaceC6091q[] mo27002d() {
            return InterfaceC6098v.m27058e();
        }
    };

    /* renamed from: e */
    static /* synthetic */ InterfaceC6091q[] m27058e() {
        return new InterfaceC6091q[0];
    }

    /* renamed from: c */
    default InterfaceC6091q[] mo27001c(Uri uri, Map<String, List<String>> map) {
        return mo27002d();
    }

    /* renamed from: d */
    InterfaceC6091q[] mo27002d();

    /* renamed from: a */
    default InterfaceC6098v mo26999a(InterfaceC77309r.a aVar) {
        return this;
    }

    /* renamed from: b */
    default InterfaceC6098v mo27000b(boolean z14) {
        return this;
    }
}
