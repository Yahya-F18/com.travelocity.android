package com.google.android.libraries.places.internal;

import java.io.IOException;
import java.util.List;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzaoo implements zzarg {
    private final zzaon zza;
    private int zzb;
    private int zzc;
    private int zzd = 0;

    private zzaoo(zzaon zzaonVar) {
        byte[] bArr = zzapy.zzb;
        this.zza = zzaonVar;
        zzaonVar.zzd = this;
    }

    private final void zzO(int i14) throws IOException {
        if ((this.zzb & 7) != i14) {
            throw new zzapz("Protocol message tag had invalid wire type.");
        }
    }

    private final void zzP(Object obj, zzarh zzarhVar, zzapa zzapaVar) throws IOException {
        zzaon zzaonVar = this.zza;
        int iZzn = zzaonVar.zzn();
        if (zzaonVar.zza >= zzaonVar.zzb) {
            throw new zzaqa("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int iZzy = zzaonVar.zzy(iZzn);
        this.zza.zza++;
        zzarhVar.zzg(obj, this, zzapaVar);
        this.zza.zzb(0);
        r4.zza--;
        this.zza.zzz(iZzy);
    }

    private final void zzQ(Object obj, zzarh zzarhVar, zzapa zzapaVar) throws IOException {
        int i14 = this.zzc;
        this.zzc = ((this.zzb >>> 3) << 3) | 4;
        try {
            zzarhVar.zzg(obj, this, zzapaVar);
            if (this.zzb == this.zzc) {
            } else {
                throw new zzaqa("Failed to parse the message.");
            }
        } finally {
            this.zzc = i14;
        }
    }

    private final void zzR(int i14) throws IOException {
        if (this.zza.zzB() != i14) {
            throw new zzaqa("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }

    private static final void zzS(int i14) throws IOException {
        if ((i14 & 3) != 0) {
            throw new zzaqa("Failed to parse the message.");
        }
    }

    private static final void zzT(int i14) throws IOException {
        if ((i14 & 7) != 0) {
            throw new zzaqa("Failed to parse the message.");
        }
    }

    public static zzaoo zza(zzaon zzaonVar) {
        zzaoo zzaooVar = zzaonVar.zzd;
        return zzaooVar != null ? zzaooVar : new zzaoo(zzaonVar);
    }

    @Override // com.google.android.libraries.places.internal.zzarg
    public final void zzA(List list) throws IOException {
        int iZza;
        int iZza2;
        if (list instanceof zzapp) {
            zzapp zzappVar = (zzapp) list;
            int i14 = this.zzb & 7;
            if (i14 != 0) {
                if (i14 != 2) {
                    throw new zzapz("Protocol message tag had invalid wire type.");
                }
                zzaon zzaonVar = this.zza;
                int iZzB = zzaonVar.zzB() + zzaonVar.zzn();
                do {
                    zzappVar.zzh(this.zza.zzg());
                } while (this.zza.zzB() < iZzB);
                zzR(iZzB);
                return;
            }
            do {
                zzappVar.zzh(this.zza.zzg());
                if (this.zza.zzA()) {
                    return;
                } else {
                    iZza2 = this.zza.zza();
                }
            } while (iZza2 == this.zzb);
        } else {
            int i15 = this.zzb & 7;
            if (i15 != 0) {
                if (i15 != 2) {
                    throw new zzapz("Protocol message tag had invalid wire type.");
                }
                zzaon zzaonVar2 = this.zza;
                int iZzB2 = zzaonVar2.zzB() + zzaonVar2.zzn();
                do {
                    list.add(Integer.valueOf(this.zza.zzg()));
                } while (this.zza.zzB() < iZzB2);
                zzR(iZzB2);
                return;
            }
            do {
                list.add(Integer.valueOf(this.zza.zzg()));
                if (this.zza.zzA()) {
                    return;
                } else {
                    iZza = this.zza.zza();
                }
            } while (iZza == this.zzb);
            iZza2 = iZza;
        }
        this.zzd = iZza2;
    }

    @Override // com.google.android.libraries.places.internal.zzarg
    public final void zzB(List list) throws IOException {
        int iZza;
        int iZza2;
        if (list instanceof zzaqj) {
            zzaqj zzaqjVar = (zzaqj) list;
            int i14 = this.zzb & 7;
            if (i14 != 1) {
                if (i14 != 2) {
                    throw new zzapz("Protocol message tag had invalid wire type.");
                }
                int iZzn = this.zza.zzn();
                zzT(iZzn);
                int iZzB = iZzn + this.zza.zzB();
                do {
                    zzaqjVar.zzf(this.zza.zzh());
                } while (this.zza.zzB() < iZzB);
                return;
            }
            do {
                zzaqjVar.zzf(this.zza.zzh());
                if (this.zza.zzA()) {
                    return;
                } else {
                    iZza2 = this.zza.zza();
                }
            } while (iZza2 == this.zzb);
        } else {
            int i15 = this.zzb & 7;
            if (i15 != 1) {
                if (i15 != 2) {
                    throw new zzapz("Protocol message tag had invalid wire type.");
                }
                int iZzn2 = this.zza.zzn();
                zzT(iZzn2);
                int iZzB2 = iZzn2 + this.zza.zzB();
                do {
                    list.add(Long.valueOf(this.zza.zzh()));
                } while (this.zza.zzB() < iZzB2);
                return;
            }
            do {
                list.add(Long.valueOf(this.zza.zzh()));
                if (this.zza.zzA()) {
                    return;
                } else {
                    iZza = this.zza.zza();
                }
            } while (iZza == this.zzb);
            iZza2 = iZza;
        }
        this.zzd = iZza2;
    }

    @Override // com.google.android.libraries.places.internal.zzarg
    public final void zzC(List list) throws IOException {
        int iZza;
        int iZza2;
        if (list instanceof zzapp) {
            zzapp zzappVar = (zzapp) list;
            int i14 = this.zzb & 7;
            if (i14 == 2) {
                int iZzn = this.zza.zzn();
                zzS(iZzn);
                int iZzB = this.zza.zzB() + iZzn;
                do {
                    zzappVar.zzh(this.zza.zzi());
                } while (this.zza.zzB() < iZzB);
                return;
            }
            if (i14 != 5) {
                throw new zzapz("Protocol message tag had invalid wire type.");
            }
            do {
                zzappVar.zzh(this.zza.zzi());
                if (this.zza.zzA()) {
                    return;
                } else {
                    iZza2 = this.zza.zza();
                }
            } while (iZza2 == this.zzb);
        } else {
            int i15 = this.zzb & 7;
            if (i15 == 2) {
                int iZzn2 = this.zza.zzn();
                zzS(iZzn2);
                int iZzB2 = this.zza.zzB() + iZzn2;
                do {
                    list.add(Integer.valueOf(this.zza.zzi()));
                } while (this.zza.zzB() < iZzB2);
                return;
            }
            if (i15 != 5) {
                throw new zzapz("Protocol message tag had invalid wire type.");
            }
            do {
                list.add(Integer.valueOf(this.zza.zzi()));
                if (this.zza.zzA()) {
                    return;
                } else {
                    iZza = this.zza.zza();
                }
            } while (iZza == this.zzb);
            iZza2 = iZza;
        }
        this.zzd = iZza2;
    }

    @Override // com.google.android.libraries.places.internal.zzarg
    public final void zzD(List list) throws IOException {
        int iZza;
        int iZza2;
        if (list instanceof zzaoc) {
            zzaoc zzaocVar = (zzaoc) list;
            int i14 = this.zzb & 7;
            if (i14 != 0) {
                if (i14 != 2) {
                    throw new zzapz("Protocol message tag had invalid wire type.");
                }
                zzaon zzaonVar = this.zza;
                int iZzB = zzaonVar.zzB() + zzaonVar.zzn();
                do {
                    zzaocVar.zzf(this.zza.zzj());
                } while (this.zza.zzB() < iZzB);
                zzR(iZzB);
                return;
            }
            do {
                zzaocVar.zzf(this.zza.zzj());
                if (this.zza.zzA()) {
                    return;
                } else {
                    iZza2 = this.zza.zza();
                }
            } while (iZza2 == this.zzb);
        } else {
            int i15 = this.zzb & 7;
            if (i15 != 0) {
                if (i15 != 2) {
                    throw new zzapz("Protocol message tag had invalid wire type.");
                }
                zzaon zzaonVar2 = this.zza;
                int iZzB2 = zzaonVar2.zzB() + zzaonVar2.zzn();
                do {
                    list.add(Boolean.valueOf(this.zza.zzj()));
                } while (this.zza.zzB() < iZzB2);
                zzR(iZzB2);
                return;
            }
            do {
                list.add(Boolean.valueOf(this.zza.zzj()));
                if (this.zza.zzA()) {
                    return;
                } else {
                    iZza = this.zza.zza();
                }
            } while (iZza == this.zzb);
            iZza2 = iZza;
        }
        this.zzd = iZza2;
    }

    public final void zzE(List list, boolean z14) throws IOException {
        int iZza;
        int iZza2;
        if ((this.zzb & 7) != 2) {
            throw new zzapz("Protocol message tag had invalid wire type.");
        }
        if ((list instanceof zzaqg) && !z14) {
            zzaqg zzaqgVar = (zzaqg) list;
            do {
                zzp();
                zzaqgVar.zzb();
                if (this.zza.zzA()) {
                    return;
                } else {
                    iZza2 = this.zza.zza();
                }
            } while (iZza2 == this.zzb);
        } else {
            do {
                list.add(z14 ? zzm() : zzl());
                if (this.zza.zzA()) {
                    return;
                } else {
                    iZza = this.zza.zza();
                }
            } while (iZza == this.zzb);
            iZza2 = iZza;
        }
        this.zzd = iZza2;
    }

    @Override // com.google.android.libraries.places.internal.zzarg
    public final void zzF(List list, zzarh zzarhVar, zzapa zzapaVar) throws IOException {
        int iZza;
        int i14 = this.zzb;
        if ((i14 & 7) != 2) {
            throw new zzapz("Protocol message tag had invalid wire type.");
        }
        do {
            Object objZza = zzarhVar.zza();
            zzP(objZza, zzarhVar, zzapaVar);
            zzarhVar.zzh(objZza);
            list.add(objZza);
            if (this.zza.zzA() || this.zzd != 0) {
                return;
            } else {
                iZza = this.zza.zza();
            }
        } while (iZza == i14);
        this.zzd = iZza;
    }

    @Override // com.google.android.libraries.places.internal.zzarg
    @Deprecated
    public final void zzG(List list, zzarh zzarhVar, zzapa zzapaVar) throws IOException {
        int iZza;
        int i14 = this.zzb;
        if ((i14 & 7) != 3) {
            throw new zzapz("Protocol message tag had invalid wire type.");
        }
        do {
            Object objZza = zzarhVar.zza();
            zzQ(objZza, zzarhVar, zzapaVar);
            zzarhVar.zzh(objZza);
            list.add(objZza);
            if (this.zza.zzA() || this.zzd != 0) {
                return;
            } else {
                iZza = this.zza.zza();
            }
        } while (iZza == i14);
        this.zzd = iZza;
    }

    @Override // com.google.android.libraries.places.internal.zzarg
    public final void zzH(List list) throws IOException {
        int iZza;
        if ((this.zzb & 7) != 2) {
            throw new zzapz("Protocol message tag had invalid wire type.");
        }
        do {
            list.add(zzp());
            if (this.zza.zzA()) {
                return;
            } else {
                iZza = this.zza.zza();
            }
        } while (iZza == this.zzb);
        this.zzd = iZza;
    }

    @Override // com.google.android.libraries.places.internal.zzarg
    public final void zzI(List list) throws IOException {
        int iZza;
        int iZza2;
        if (list instanceof zzapp) {
            zzapp zzappVar = (zzapp) list;
            int i14 = this.zzb & 7;
            if (i14 != 0) {
                if (i14 != 2) {
                    throw new zzapz("Protocol message tag had invalid wire type.");
                }
                zzaon zzaonVar = this.zza;
                int iZzB = zzaonVar.zzB() + zzaonVar.zzn();
                do {
                    zzappVar.zzh(this.zza.zzn());
                } while (this.zza.zzB() < iZzB);
                zzR(iZzB);
                return;
            }
            do {
                zzappVar.zzh(this.zza.zzn());
                if (this.zza.zzA()) {
                    return;
                } else {
                    iZza2 = this.zza.zza();
                }
            } while (iZza2 == this.zzb);
        } else {
            int i15 = this.zzb & 7;
            if (i15 != 0) {
                if (i15 != 2) {
                    throw new zzapz("Protocol message tag had invalid wire type.");
                }
                zzaon zzaonVar2 = this.zza;
                int iZzB2 = zzaonVar2.zzB() + zzaonVar2.zzn();
                do {
                    list.add(Integer.valueOf(this.zza.zzn()));
                } while (this.zza.zzB() < iZzB2);
                zzR(iZzB2);
                return;
            }
            do {
                list.add(Integer.valueOf(this.zza.zzn()));
                if (this.zza.zzA()) {
                    return;
                } else {
                    iZza = this.zza.zza();
                }
            } while (iZza == this.zzb);
            iZza2 = iZza;
        }
        this.zzd = iZza2;
    }

    @Override // com.google.android.libraries.places.internal.zzarg
    public final void zzJ(List list) throws IOException {
        int iZza;
        int iZza2;
        if (list instanceof zzapp) {
            zzapp zzappVar = (zzapp) list;
            int i14 = this.zzb & 7;
            if (i14 != 0) {
                if (i14 != 2) {
                    throw new zzapz("Protocol message tag had invalid wire type.");
                }
                zzaon zzaonVar = this.zza;
                int iZzB = zzaonVar.zzB() + zzaonVar.zzn();
                do {
                    zzappVar.zzh(this.zza.zzo());
                } while (this.zza.zzB() < iZzB);
                zzR(iZzB);
                return;
            }
            do {
                zzappVar.zzh(this.zza.zzo());
                if (this.zza.zzA()) {
                    return;
                } else {
                    iZza2 = this.zza.zza();
                }
            } while (iZza2 == this.zzb);
        } else {
            int i15 = this.zzb & 7;
            if (i15 != 0) {
                if (i15 != 2) {
                    throw new zzapz("Protocol message tag had invalid wire type.");
                }
                zzaon zzaonVar2 = this.zza;
                int iZzB2 = zzaonVar2.zzB() + zzaonVar2.zzn();
                do {
                    list.add(Integer.valueOf(this.zza.zzo()));
                } while (this.zza.zzB() < iZzB2);
                zzR(iZzB2);
                return;
            }
            do {
                list.add(Integer.valueOf(this.zza.zzo()));
                if (this.zza.zzA()) {
                    return;
                } else {
                    iZza = this.zza.zza();
                }
            } while (iZza == this.zzb);
            iZza2 = iZza;
        }
        this.zzd = iZza2;
    }

    @Override // com.google.android.libraries.places.internal.zzarg
    public final void zzK(List list) throws IOException {
        int iZza;
        int iZza2;
        if (list instanceof zzapp) {
            zzapp zzappVar = (zzapp) list;
            int i14 = this.zzb & 7;
            if (i14 == 2) {
                int iZzn = this.zza.zzn();
                zzS(iZzn);
                int iZzB = this.zza.zzB() + iZzn;
                do {
                    zzappVar.zzh(this.zza.zzp());
                } while (this.zza.zzB() < iZzB);
                return;
            }
            if (i14 != 5) {
                throw new zzapz("Protocol message tag had invalid wire type.");
            }
            do {
                zzappVar.zzh(this.zza.zzp());
                if (this.zza.zzA()) {
                    return;
                } else {
                    iZza2 = this.zza.zza();
                }
            } while (iZza2 == this.zzb);
        } else {
            int i15 = this.zzb & 7;
            if (i15 == 2) {
                int iZzn2 = this.zza.zzn();
                zzS(iZzn2);
                int iZzB2 = this.zza.zzB() + iZzn2;
                do {
                    list.add(Integer.valueOf(this.zza.zzp()));
                } while (this.zza.zzB() < iZzB2);
                return;
            }
            if (i15 != 5) {
                throw new zzapz("Protocol message tag had invalid wire type.");
            }
            do {
                list.add(Integer.valueOf(this.zza.zzp()));
                if (this.zza.zzA()) {
                    return;
                } else {
                    iZza = this.zza.zza();
                }
            } while (iZza == this.zzb);
            iZza2 = iZza;
        }
        this.zzd = iZza2;
    }

    @Override // com.google.android.libraries.places.internal.zzarg
    public final void zzL(List list) throws IOException {
        int iZza;
        int iZza2;
        if (list instanceof zzaqj) {
            zzaqj zzaqjVar = (zzaqj) list;
            int i14 = this.zzb & 7;
            if (i14 != 1) {
                if (i14 != 2) {
                    throw new zzapz("Protocol message tag had invalid wire type.");
                }
                int iZzn = this.zza.zzn();
                zzT(iZzn);
                int iZzB = iZzn + this.zza.zzB();
                do {
                    zzaqjVar.zzf(this.zza.zzq());
                } while (this.zza.zzB() < iZzB);
                return;
            }
            do {
                zzaqjVar.zzf(this.zza.zzq());
                if (this.zza.zzA()) {
                    return;
                } else {
                    iZza2 = this.zza.zza();
                }
            } while (iZza2 == this.zzb);
        } else {
            int i15 = this.zzb & 7;
            if (i15 != 1) {
                if (i15 != 2) {
                    throw new zzapz("Protocol message tag had invalid wire type.");
                }
                int iZzn2 = this.zza.zzn();
                zzT(iZzn2);
                int iZzB2 = iZzn2 + this.zza.zzB();
                do {
                    list.add(Long.valueOf(this.zza.zzq()));
                } while (this.zza.zzB() < iZzB2);
                return;
            }
            do {
                list.add(Long.valueOf(this.zza.zzq()));
                if (this.zza.zzA()) {
                    return;
                } else {
                    iZza = this.zza.zza();
                }
            } while (iZza == this.zzb);
            iZza2 = iZza;
        }
        this.zzd = iZza2;
    }

    @Override // com.google.android.libraries.places.internal.zzarg
    public final void zzM(List list) throws IOException {
        int iZza;
        int iZza2;
        if (list instanceof zzapp) {
            zzapp zzappVar = (zzapp) list;
            int i14 = this.zzb & 7;
            if (i14 != 0) {
                if (i14 != 2) {
                    throw new zzapz("Protocol message tag had invalid wire type.");
                }
                zzaon zzaonVar = this.zza;
                int iZzB = zzaonVar.zzB() + zzaonVar.zzn();
                do {
                    zzappVar.zzh(this.zza.zzr());
                } while (this.zza.zzB() < iZzB);
                zzR(iZzB);
                return;
            }
            do {
                zzappVar.zzh(this.zza.zzr());
                if (this.zza.zzA()) {
                    return;
                } else {
                    iZza2 = this.zza.zza();
                }
            } while (iZza2 == this.zzb);
        } else {
            int i15 = this.zzb & 7;
            if (i15 != 0) {
                if (i15 != 2) {
                    throw new zzapz("Protocol message tag had invalid wire type.");
                }
                zzaon zzaonVar2 = this.zza;
                int iZzB2 = zzaonVar2.zzB() + zzaonVar2.zzn();
                do {
                    list.add(Integer.valueOf(this.zza.zzr()));
                } while (this.zza.zzB() < iZzB2);
                zzR(iZzB2);
                return;
            }
            do {
                list.add(Integer.valueOf(this.zza.zzr()));
                if (this.zza.zzA()) {
                    return;
                } else {
                    iZza = this.zza.zza();
                }
            } while (iZza == this.zzb);
            iZza2 = iZza;
        }
        this.zzd = iZza2;
    }

    @Override // com.google.android.libraries.places.internal.zzarg
    public final void zzN(List list) throws IOException {
        int iZza;
        int iZza2;
        if (list instanceof zzaqj) {
            zzaqj zzaqjVar = (zzaqj) list;
            int i14 = this.zzb & 7;
            if (i14 != 0) {
                if (i14 != 2) {
                    throw new zzapz("Protocol message tag had invalid wire type.");
                }
                zzaon zzaonVar = this.zza;
                int iZzB = zzaonVar.zzB() + zzaonVar.zzn();
                do {
                    zzaqjVar.zzf(this.zza.zzs());
                } while (this.zza.zzB() < iZzB);
                zzR(iZzB);
                return;
            }
            do {
                zzaqjVar.zzf(this.zza.zzs());
                if (this.zza.zzA()) {
                    return;
                } else {
                    iZza2 = this.zza.zza();
                }
            } while (iZza2 == this.zzb);
        } else {
            int i15 = this.zzb & 7;
            if (i15 != 0) {
                if (i15 != 2) {
                    throw new zzapz("Protocol message tag had invalid wire type.");
                }
                zzaon zzaonVar2 = this.zza;
                int iZzB2 = zzaonVar2.zzB() + zzaonVar2.zzn();
                do {
                    list.add(Long.valueOf(this.zza.zzs()));
                } while (this.zza.zzB() < iZzB2);
                zzR(iZzB2);
                return;
            }
            do {
                list.add(Long.valueOf(this.zza.zzs()));
                if (this.zza.zzA()) {
                    return;
                } else {
                    iZza = this.zza.zza();
                }
            } while (iZza == this.zzb);
            iZza2 = iZza;
        }
        this.zzd = iZza2;
    }

    @Override // com.google.android.libraries.places.internal.zzarg
    public final int zzb() throws IOException {
        int iZza = this.zzd;
        if (iZza != 0) {
            this.zzb = iZza;
            this.zzd = 0;
        } else {
            iZza = this.zza.zza();
            this.zzb = iZza;
        }
        if (iZza == 0 || iZza == this.zzc) {
            return Integer.MAX_VALUE;
        }
        return iZza >>> 3;
    }

    @Override // com.google.android.libraries.places.internal.zzarg
    public final int zzc() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.places.internal.zzarg
    public final double zzd() throws IOException {
        zzO(1);
        return this.zza.zzc();
    }

    @Override // com.google.android.libraries.places.internal.zzarg
    public final float zze() throws IOException {
        zzO(5);
        return this.zza.zzd();
    }

    @Override // com.google.android.libraries.places.internal.zzarg
    public final long zzf() throws IOException {
        zzO(0);
        return this.zza.zze();
    }

    @Override // com.google.android.libraries.places.internal.zzarg
    public final long zzg() throws IOException {
        zzO(0);
        return this.zza.zzf();
    }

    @Override // com.google.android.libraries.places.internal.zzarg
    public final int zzh() throws IOException {
        zzO(0);
        return this.zza.zzg();
    }

    @Override // com.google.android.libraries.places.internal.zzarg
    public final long zzi() throws IOException {
        zzO(1);
        return this.zza.zzh();
    }

    @Override // com.google.android.libraries.places.internal.zzarg
    public final int zzj() throws IOException {
        zzO(5);
        return this.zza.zzi();
    }

    @Override // com.google.android.libraries.places.internal.zzarg
    public final boolean zzk() throws IOException {
        zzO(0);
        return this.zza.zzj();
    }

    @Override // com.google.android.libraries.places.internal.zzarg
    public final String zzl() throws IOException {
        zzO(2);
        return this.zza.zzk();
    }

    @Override // com.google.android.libraries.places.internal.zzarg
    public final String zzm() throws IOException {
        zzO(2);
        return this.zza.zzl();
    }

    @Override // com.google.android.libraries.places.internal.zzarg
    public final void zzn(Object obj, zzarh zzarhVar, zzapa zzapaVar) throws IOException {
        zzO(2);
        zzP(obj, zzarhVar, zzapaVar);
    }

    @Override // com.google.android.libraries.places.internal.zzarg
    public final void zzo(Object obj, zzarh zzarhVar, zzapa zzapaVar) throws IOException {
        zzO(3);
        zzQ(obj, zzarhVar, zzapaVar);
    }

    @Override // com.google.android.libraries.places.internal.zzarg
    public final zzaok zzp() throws IOException {
        zzO(2);
        return this.zza.zzm();
    }

    @Override // com.google.android.libraries.places.internal.zzarg
    public final int zzq() throws IOException {
        zzO(0);
        return this.zza.zzn();
    }

    @Override // com.google.android.libraries.places.internal.zzarg
    public final int zzr() throws IOException {
        zzO(0);
        return this.zza.zzo();
    }

    @Override // com.google.android.libraries.places.internal.zzarg
    public final int zzs() throws IOException {
        zzO(5);
        return this.zza.zzp();
    }

    @Override // com.google.android.libraries.places.internal.zzarg
    public final long zzt() throws IOException {
        zzO(1);
        return this.zza.zzq();
    }

    @Override // com.google.android.libraries.places.internal.zzarg
    public final int zzu() throws IOException {
        zzO(0);
        return this.zza.zzr();
    }

    @Override // com.google.android.libraries.places.internal.zzarg
    public final long zzv() throws IOException {
        zzO(0);
        return this.zza.zzs();
    }

    @Override // com.google.android.libraries.places.internal.zzarg
    public final void zzw(List list) throws IOException {
        int iZza;
        int iZza2;
        if (list instanceof zzaov) {
            zzaov zzaovVar = (zzaov) list;
            int i14 = this.zzb & 7;
            if (i14 != 1) {
                if (i14 != 2) {
                    throw new zzapz("Protocol message tag had invalid wire type.");
                }
                int iZzn = this.zza.zzn();
                zzT(iZzn);
                int iZzB = iZzn + this.zza.zzB();
                do {
                    zzaovVar.zzf(this.zza.zzc());
                } while (this.zza.zzB() < iZzB);
                return;
            }
            do {
                zzaovVar.zzf(this.zza.zzc());
                if (this.zza.zzA()) {
                    return;
                } else {
                    iZza2 = this.zza.zza();
                }
            } while (iZza2 == this.zzb);
        } else {
            int i15 = this.zzb & 7;
            if (i15 != 1) {
                if (i15 != 2) {
                    throw new zzapz("Protocol message tag had invalid wire type.");
                }
                int iZzn2 = this.zza.zzn();
                zzT(iZzn2);
                int iZzB2 = iZzn2 + this.zza.zzB();
                do {
                    list.add(Double.valueOf(this.zza.zzc()));
                } while (this.zza.zzB() < iZzB2);
                return;
            }
            do {
                list.add(Double.valueOf(this.zza.zzc()));
                if (this.zza.zzA()) {
                    return;
                } else {
                    iZza = this.zza.zza();
                }
            } while (iZza == this.zzb);
            iZza2 = iZza;
        }
        this.zzd = iZza2;
    }

    @Override // com.google.android.libraries.places.internal.zzarg
    public final void zzx(List list) throws IOException {
        int iZza;
        int iZza2;
        if (list instanceof zzaph) {
            zzaph zzaphVar = (zzaph) list;
            int i14 = this.zzb & 7;
            if (i14 == 2) {
                int iZzn = this.zza.zzn();
                zzS(iZzn);
                int iZzB = this.zza.zzB() + iZzn;
                do {
                    zzaphVar.zzf(this.zza.zzd());
                } while (this.zza.zzB() < iZzB);
                return;
            }
            if (i14 != 5) {
                throw new zzapz("Protocol message tag had invalid wire type.");
            }
            do {
                zzaphVar.zzf(this.zza.zzd());
                if (this.zza.zzA()) {
                    return;
                } else {
                    iZza2 = this.zza.zza();
                }
            } while (iZza2 == this.zzb);
        } else {
            int i15 = this.zzb & 7;
            if (i15 == 2) {
                int iZzn2 = this.zza.zzn();
                zzS(iZzn2);
                int iZzB2 = this.zza.zzB() + iZzn2;
                do {
                    list.add(Float.valueOf(this.zza.zzd()));
                } while (this.zza.zzB() < iZzB2);
                return;
            }
            if (i15 != 5) {
                throw new zzapz("Protocol message tag had invalid wire type.");
            }
            do {
                list.add(Float.valueOf(this.zza.zzd()));
                if (this.zza.zzA()) {
                    return;
                } else {
                    iZza = this.zza.zza();
                }
            } while (iZza == this.zzb);
            iZza2 = iZza;
        }
        this.zzd = iZza2;
    }

    @Override // com.google.android.libraries.places.internal.zzarg
    public final void zzy(List list) throws IOException {
        int iZza;
        int iZza2;
        if (list instanceof zzaqj) {
            zzaqj zzaqjVar = (zzaqj) list;
            int i14 = this.zzb & 7;
            if (i14 != 0) {
                if (i14 != 2) {
                    throw new zzapz("Protocol message tag had invalid wire type.");
                }
                zzaon zzaonVar = this.zza;
                int iZzB = zzaonVar.zzB() + zzaonVar.zzn();
                do {
                    zzaqjVar.zzf(this.zza.zze());
                } while (this.zza.zzB() < iZzB);
                zzR(iZzB);
                return;
            }
            do {
                zzaqjVar.zzf(this.zza.zze());
                if (this.zza.zzA()) {
                    return;
                } else {
                    iZza2 = this.zza.zza();
                }
            } while (iZza2 == this.zzb);
        } else {
            int i15 = this.zzb & 7;
            if (i15 != 0) {
                if (i15 != 2) {
                    throw new zzapz("Protocol message tag had invalid wire type.");
                }
                zzaon zzaonVar2 = this.zza;
                int iZzB2 = zzaonVar2.zzB() + zzaonVar2.zzn();
                do {
                    list.add(Long.valueOf(this.zza.zze()));
                } while (this.zza.zzB() < iZzB2);
                zzR(iZzB2);
                return;
            }
            do {
                list.add(Long.valueOf(this.zza.zze()));
                if (this.zza.zzA()) {
                    return;
                } else {
                    iZza = this.zza.zza();
                }
            } while (iZza == this.zzb);
            iZza2 = iZza;
        }
        this.zzd = iZza2;
    }

    @Override // com.google.android.libraries.places.internal.zzarg
    public final void zzz(List list) throws IOException {
        int iZza;
        int iZza2;
        if (list instanceof zzaqj) {
            zzaqj zzaqjVar = (zzaqj) list;
            int i14 = this.zzb & 7;
            if (i14 != 0) {
                if (i14 != 2) {
                    throw new zzapz("Protocol message tag had invalid wire type.");
                }
                zzaon zzaonVar = this.zza;
                int iZzB = zzaonVar.zzB() + zzaonVar.zzn();
                do {
                    zzaqjVar.zzf(this.zza.zzf());
                } while (this.zza.zzB() < iZzB);
                zzR(iZzB);
                return;
            }
            do {
                zzaqjVar.zzf(this.zza.zzf());
                if (this.zza.zzA()) {
                    return;
                } else {
                    iZza2 = this.zza.zza();
                }
            } while (iZza2 == this.zzb);
        } else {
            int i15 = this.zzb & 7;
            if (i15 != 0) {
                if (i15 != 2) {
                    throw new zzapz("Protocol message tag had invalid wire type.");
                }
                zzaon zzaonVar2 = this.zza;
                int iZzB2 = zzaonVar2.zzB() + zzaonVar2.zzn();
                do {
                    list.add(Long.valueOf(this.zza.zzf()));
                } while (this.zza.zzB() < iZzB2);
                zzR(iZzB2);
                return;
            }
            do {
                list.add(Long.valueOf(this.zza.zzf()));
                if (this.zza.zzA()) {
                    return;
                } else {
                    iZza = this.zza.zza();
                }
            } while (iZza == this.zzb);
            iZza2 = iZza;
        }
        this.zzd = iZza2;
    }
}
