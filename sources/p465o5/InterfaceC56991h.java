package p465o5;

import android.net.Uri;
import androidx.media3.common.C4165a;
import androidx.media3.common.util.C4185e0;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import p037b6.InterfaceC6093r;
import p425m5.C46288v3;
import p664v6.InterfaceC77309r;

/* compiled from: HlsExtractorFactory.java */
/* renamed from: o5.h */
/* loaded from: classes.dex */
public interface InterfaceC56991h {

    /* renamed from: a */
    public static final InterfaceC56991h f225809a = new C56987d();

    /* renamed from: d */
    InterfaceC56994k mo177669d(Uri uri, C4165a c4165a, List<C4165a> list, C4185e0 c4185e0, Map<String, List<String>> map, InterfaceC6093r interfaceC6093r, C46288v3 c46288v3) throws IOException;

    /* renamed from: a */
    default InterfaceC56991h mo177666a(InterfaceC77309r.a aVar) {
        return this;
    }

    /* renamed from: b */
    default InterfaceC56991h mo177667b(boolean z14) {
        return this;
    }

    /* renamed from: c */
    default C4165a mo177668c(C4165a c4165a) {
        return c4165a;
    }
}
