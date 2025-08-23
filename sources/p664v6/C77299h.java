package p664v6;

import androidx.media3.common.C4165a;
import java.util.Objects;
import p009a7.C0312a;
import p038b7.C6115d;
import p056c7.C7578a;
import p171d7.C21296a;
import p171d7.C21302g;
import p664v6.InterfaceC77309r;
import p729x6.C81644a;
import p766y6.C84873a;
import p801z6.C86875b;

/* compiled from: DefaultSubtitleParserFactory.java */
/* renamed from: v6.h */
/* loaded from: classes12.dex */
public final class C77299h implements InterfaceC77309r.a {
    @Override // p664v6.InterfaceC77309r.a
    /* renamed from: a */
    public boolean mo242584a(C4165a c4165a) {
        String str = c4165a.f22776l;
        return Objects.equals(str, "text/x-ssa") || Objects.equals(str, "text/vtt") || Objects.equals(str, "application/x-mp4-vtt") || Objects.equals(str, "application/x-subrip") || Objects.equals(str, "application/x-quicktime-tx3g") || Objects.equals(str, "application/pgs") || Objects.equals(str, "application/dvbsubs") || Objects.equals(str, "application/ttml+xml");
    }

    @Override // p664v6.InterfaceC77309r.a
    /* renamed from: b */
    public int mo242585b(C4165a c4165a) {
        String str = c4165a.f22776l;
        if (str != null) {
            switch (str) {
                case "application/dvbsubs":
                case "application/pgs":
                case "application/x-mp4-vtt":
                    return 2;
                case "text/vtt":
                    return 1;
                case "application/x-quicktime-tx3g":
                    return 2;
                case "text/x-ssa":
                case "application/x-subrip":
                case "application/ttml+xml":
                    return 1;
            }
        }
        throw new IllegalArgumentException("Unsupported MIME type: " + str);
    }

    @Override // p664v6.InterfaceC77309r.a
    /* renamed from: c */
    public InterfaceC77309r mo242586c(C4165a c4165a) {
        String str = c4165a.f22776l;
        if (str != null) {
            switch (str) {
                case "application/dvbsubs":
                    return new C81644a(c4165a.f22778n);
                case "application/pgs":
                    return new C84873a();
                case "application/x-mp4-vtt":
                    return new C21296a();
                case "text/vtt":
                    return new C21302g();
                case "application/x-quicktime-tx3g":
                    return new C7578a(c4165a.f22778n);
                case "text/x-ssa":
                    return new C86875b(c4165a.f22778n);
                case "application/x-subrip":
                    return new C0312a();
                case "application/ttml+xml":
                    return new C6115d();
            }
        }
        throw new IllegalArgumentException("Unsupported MIME type: " + str);
    }
}
