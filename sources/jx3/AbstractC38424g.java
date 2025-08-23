package jx3;

import hx3.EnumC33278c;
import java.nio.ByteBuffer;
import mx3.C53338b;
import org.java_websocket.exceptions.InvalidDataException;

/* compiled from: FramedataImpl1.java */
/* renamed from: jx3.g */
/* loaded from: classes11.dex */
public abstract class AbstractC38424g implements InterfaceC38423f {

    /* renamed from: b */
    public EnumC33278c f148341b;

    /* renamed from: c */
    public ByteBuffer f148342c = C53338b.m167182a();

    /* renamed from: a */
    public boolean f148340a = true;

    /* renamed from: d */
    public boolean f148343d = false;

    /* renamed from: e */
    public boolean f148344e = false;

    /* renamed from: f */
    public boolean f148345f = false;

    /* renamed from: g */
    public boolean f148346g = false;

    /* compiled from: FramedataImpl1.java */
    /* renamed from: jx3.g$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f148347a;

        static {
            int[] iArr = new int[EnumC33278c.values().length];
            f148347a = iArr;
            try {
                iArr[EnumC33278c.PING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f148347a[EnumC33278c.PONG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f148347a[EnumC33278c.TEXT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f148347a[EnumC33278c.BINARY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f148347a[EnumC33278c.CLOSING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f148347a[EnumC33278c.CONTINUOUS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public AbstractC38424g(EnumC33278c enumC33278c) {
        this.f148341b = enumC33278c;
    }

    /* renamed from: g */
    public static AbstractC38424g m114934g(EnumC33278c enumC33278c) {
        if (enumC33278c == null) {
            throw new IllegalArgumentException("Supplied opcode cannot be null");
        }
        switch (a.f148347a[enumC33278c.ordinal()]) {
            case 1:
                return new C38425h();
            case 2:
                return new C38426i();
            case 3:
                return new C38427j();
            case 4:
                return new C38418a();
            case 5:
                return new C38419b();
            case 6:
                return new C38420c();
            default:
                throw new IllegalArgumentException("Supplied opcode is invalid");
        }
    }

    @Override // jx3.InterfaceC38423f
    /* renamed from: a */
    public ByteBuffer mo114920a() {
        return this.f148342c;
    }

    @Override // jx3.InterfaceC38423f
    /* renamed from: b */
    public boolean mo114929b() {
        return this.f148344e;
    }

    @Override // jx3.InterfaceC38423f
    /* renamed from: c */
    public boolean mo114930c() {
        return this.f148345f;
    }

    @Override // jx3.InterfaceC38423f
    /* renamed from: d */
    public EnumC33278c mo114931d() {
        return this.f148341b;
    }

    @Override // jx3.InterfaceC38423f
    /* renamed from: e */
    public boolean mo114932e() {
        return this.f148346g;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            AbstractC38424g abstractC38424g = (AbstractC38424g) obj;
            if (this.f148340a != abstractC38424g.f148340a || this.f148343d != abstractC38424g.f148343d || this.f148344e != abstractC38424g.f148344e || this.f148345f != abstractC38424g.f148345f || this.f148346g != abstractC38424g.f148346g || this.f148341b != abstractC38424g.f148341b) {
                return false;
            }
            ByteBuffer byteBuffer = this.f148342c;
            if (byteBuffer != null) {
                return byteBuffer.equals(abstractC38424g.f148342c);
            }
            if (abstractC38424g.f148342c == null) {
                return true;
            }
        }
        return false;
    }

    @Override // jx3.InterfaceC38423f
    /* renamed from: f */
    public boolean mo114933f() {
        return this.f148340a;
    }

    /* renamed from: h */
    public abstract void mo114921h() throws InvalidDataException;

    public int hashCode() {
        int iHashCode = (((this.f148340a ? 1 : 0) * 31) + this.f148341b.hashCode()) * 31;
        ByteBuffer byteBuffer = this.f148342c;
        return ((((((((iHashCode + (byteBuffer != null ? byteBuffer.hashCode() : 0)) * 31) + (this.f148343d ? 1 : 0)) * 31) + (this.f148344e ? 1 : 0)) * 31) + (this.f148345f ? 1 : 0)) * 31) + (this.f148346g ? 1 : 0);
    }

    /* renamed from: i */
    public void m114935i(boolean z14) {
        this.f148340a = z14;
    }

    /* renamed from: j */
    public void mo114922j(ByteBuffer byteBuffer) {
        this.f148342c = byteBuffer;
    }

    /* renamed from: k */
    public void m114936k(boolean z14) {
        this.f148344e = z14;
    }

    /* renamed from: l */
    public void m114937l(boolean z14) {
        this.f148345f = z14;
    }

    /* renamed from: m */
    public void m114938m(boolean z14) {
        this.f148346g = z14;
    }

    /* renamed from: n */
    public void m114939n(boolean z14) {
        this.f148343d = z14;
    }

    public String toString() {
        StringBuilder sb4 = new StringBuilder();
        sb4.append("Framedata{ opcode:");
        sb4.append(mo114931d());
        sb4.append(", fin:");
        sb4.append(mo114933f());
        sb4.append(", rsv1:");
        sb4.append(mo114929b());
        sb4.append(", rsv2:");
        sb4.append(mo114930c());
        sb4.append(", rsv3:");
        sb4.append(mo114932e());
        sb4.append(", payload length:[pos:");
        sb4.append(this.f148342c.position());
        sb4.append(", len:");
        sb4.append(this.f148342c.remaining());
        sb4.append("], payload:");
        sb4.append(this.f148342c.remaining() > 1000 ? "(too big to display)" : new String(this.f148342c.array()));
        sb4.append('}');
        return sb4.toString();
    }
}
