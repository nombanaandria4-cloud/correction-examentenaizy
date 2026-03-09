<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Système de Calcul de Notes</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <!-- Barre de navigation -->
    <nav class="navbar">
        <div class="nav-container">
            <div class="nav-brand">
                <a href="${pageContext.request.contextPath}/">
                    <span class="nav-logo">🎓</span>
                    <span class="nav-title">Système de Notes</span>
                </a>
            </div>
            <div class="nav-menu">
                <a href="${pageContext.request.contextPath}/notes/calcul" class="nav-item ${pageContext.request.requestURI.contains('notes/calcul') ? 'active' : ''}">
                    🧮 Calcul
                </a>
                <a href="${pageContext.request.contextPath}/candidats" class="nav-item ${pageContext.request.requestURI.contains('candidats') ? 'active' : ''}">
                    👨‍🎓 Candidats
                </a>
                <a href="${pageContext.request.contextPath}/matieres" class="nav-item ${pageContext.request.requestURI.contains('matieres') ? 'active' : ''}">
                    📚 Matières
                </a>
                <a href="${pageContext.request.contextPath}/correcteurs" class="nav-item ${pageContext.request.requestURI.contains('correcteurs') ? 'active' : ''}">
                    👨‍🏫 Correcteurs
                </a>
                <a href="${pageContext.request.contextPath}/notes" class="nav-item ${pageContext.request.requestURI.contains('/notes') && !pageContext.request.requestURI.contains('calcul') ? 'active' : ''}">
                    📝 Notes
                </a>
                <a href="${pageContext.request.contextPath}/feuilles" class="nav-item ${pageContext.request.requestURI.contains('feuilles') ? 'active' : ''}">
                    📄 Feuilles
                </a>
                <a href="${pageContext.request.contextPath}/operateurs" class="nav-item ${pageContext.request.requestURI.contains('operateurs') ? 'active' : ''}">
                    ⚙️ Opérateurs
                </a>
                <a href="${pageContext.request.contextPath}/resolutions" class="nav-item ${pageContext.request.requestURI.contains('resolutions') ? 'active' : ''}">
                    🎯 Résolutions
                </a>
            </div>
        </div>
    </nav>

    <div class="container">
        <div class="card">
            <div class="header">
                <h1>🎓 Système de Calcul de Notes</h1>
                <p>Gestion complète avec CRUD</p>
            </div>
            <div class="card-body">
                <div class="menu-grid">
                    <a href="${pageContext.request.contextPath}/notes/calcul" class="menu-item">
                        <div class="menu-icon">🧮</div>
                        <div class="menu-title">Calcul de Notes</div>
                        <div class="menu-desc">Calculer la note finale d'un élève</div>
                    </a>

                    <a href="${pageContext.request.contextPath}/candidats" class="menu-item">
                        <div class="menu-icon">👨‍🎓</div>
                        <div class="menu-title">Candidats</div>
                        <div class="menu-desc">Gérer les élèves (CRUD)</div>
                    </a>

                    <a href="${pageContext.request.contextPath}/matieres" class="menu-item">
                        <div class="menu-icon">📚</div>
                        <div class="menu-title">Matières</div>
                        <div class="menu-desc">Gérer les matières (CRUD)</div>
                    </a>

                    <a href="${pageContext.request.contextPath}/correcteurs" class="menu-item">
                        <div class="menu-icon">👨‍🏫</div>
                        <div class="menu-title">Correcteurs</div>
                        <div class="menu-desc">Gérer les correcteurs (CRUD)</div>
                    </a>

                    <a href="${pageContext.request.contextPath}/notes" class="menu-item">
                        <div class="menu-icon">📝</div>
                        <div class="menu-title">Notes</div>
                        <div class="menu-desc">Gérer les notes (CRUD)</div>
                    </a>

                    <a href="${pageContext.request.contextPath}/feuilles" class="menu-item">
                        <div class="menu-icon">📄</div>
                        <div class="menu-title">Feuilles</div>
                        <div class="menu-desc">Gérer les feuilles d'examen (CRUD)</div>
                    </a>

                    <a href="${pageContext.request.contextPath}/operateurs" class="menu-item">
                        <div class="menu-icon">⚙️</div>
                        <div class="menu-title">Opérateurs</div>
                        <div class="menu-desc">Gérer les opérateurs de calcul (CRUD)</div>
                    </a>

                    <a href="${pageContext.request.contextPath}/resolutions" class="menu-item">
                        <div class="menu-icon">🎯</div>
                        <div class="menu-title">Résolutions</div>
                        <div class="menu-desc">Gérer les stratégies de résolution (CRUD)</div>
                    </a>
                </div>

                </div>
        </div>
    </div>

    <style>
        .menu-grid {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(280px, 1fr));
            gap: 25px;
            margin-top: 20px;
        }

        .menu-item {
            background: linear-gradient(145deg, rgba(26, 26, 46, 0.8), rgba(76, 29, 149, 0.2));
            border: 1px solid rgba(139, 92, 246, 0.3);
            border-radius: 20px;
            padding: 30px;
            text-decoration: none;
            color: var(--blanc-neon);
            transition: all 0.4s cubic-bezier(0.175, 0.885, 0.32, 1.275);
            box-shadow: 0 10px 30px rgba(139, 92, 246, 0.3);
            backdrop-filter: blur(10px);
            position: relative;
            overflow: hidden;
        }

        .menu-item::before {
            content: '';
            position: absolute;
            top: -2px;
            left: -2px;
            right: -2px;
            bottom: -2px;
            background: linear-gradient(45deg, var(--cyan-neon), var(--violet-neon), var(--rose-neon), var(--cyan-neon));
            border-radius: 20px;
            z-index: -1;
            animation: bordureAnimée 3s linear infinite;
            opacity: 0;
            transition: opacity 0.3s ease;
        }

        .menu-item:hover {
            transform: translateY(-15px) scale(1.05);
            box-shadow: 0 20px 40px rgba(139, 92, 246, 0.6);
            border-color: var(--cyan-neon);
        }

        .menu-item:hover::before {
            opacity: 1;
        }

        .menu-icon {
            font-size: 3rem;
            margin-bottom: 15px;
            text-align: center;
        }

        .menu-title {
            font-size: 1.5rem;
            font-weight: 700;
            margin-bottom: 10px;
            text-transform: uppercase;
            letter-spacing: 1px;
            text-shadow: 0 0 20px rgba(139, 92, 246, 0.5);
        }

        .menu-desc {
            font-size: 1rem;
            opacity: 0.8;
            text-align: center;
        }

        @media (max-width: 768px) {
            .menu-grid {
                grid-template-columns: 1fr;
                gap: 20px;
            }
            
            .menu-item {
                padding: 25px;
            }
            
            .menu-icon {
                font-size: 2.5rem;
            }
            
            .menu-title {
                font-size: 1.3rem;
            }
        }
    </style>
</body>
</html>
