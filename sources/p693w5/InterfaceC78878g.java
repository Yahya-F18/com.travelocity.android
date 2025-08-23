package p693w5;

import androidx.media3.common.C4165a;
import java.util.Objects;
import p664v6.C77299h;
import p664v6.InterfaceC77303l;
import p664v6.InterfaceC77309r;
import p694w6.C78898a;
import p694w6.C78900c;

/* compiled from: SubtitleDecoderFactory.java */
/* renamed from: w5.g */
/* loaded from: classes.dex */
public interface InterfaceC78878g {

    /* renamed from: a */
    public static final InterfaceC78878g f323638a = new a();

    /* compiled from: SubtitleDecoderFactory.java */
    /* renamed from: w5.g$a */
    public class a implements InterfaceC78878g {

        /* renamed from: b */
        public final C77299h f323639b = new C77299h();

        @Override // p693w5.InterfaceC78878g
        /* renamed from: a */
        public boolean mo247619a(C4165a c4165a) {
            String str = c4165a.f22776l;
            return this.f323639b.mo242584a(c4165a) || Objects.equals(str, "application/cea-608") || Objects.equals(str, "application/x-mp4-cea-608") || Objects.equals(str, "application/cea-708");
        }

        @Override // p693w5.InterfaceC78878g
        /* renamed from: b */
        public InterfaceC77303l mo247620b(C4165a c4165a) {
            String str = c4165a.f22776l;
            if (str != null) {
                switch (str) {
                    case "application/x-mp4-cea-608":
                    case "application/cea-608":
                        return new C78898a(str, c4165a.f22759D, 16000L);
                    case "application/cea-708":
                        return new C78900c(c4165a.f22759D, c4165a.f22778n);
                }
            }
            if (!this.f323639b.mo242584a(c4165a)) {
                throw new IllegalArgumentException("Attempted to create decoder for unsupported MIME type: " + str);
            }
            InterfaceC77309r interfaceC77309rMo242586c = this.f323639b.mo242586c(c4165a);
            return new C78873b(interfaceC77309rMo242586c.getClass().getSimpleName() + "Decoder", interfaceC77309rMo242586c);
        }
    }

    /* renamed from: a */
    boolean mo247619a(C4165a c4165a);

    /* renamed from: b */
    InterfaceC77303l mo247620b(C4165a c4165a);
}
