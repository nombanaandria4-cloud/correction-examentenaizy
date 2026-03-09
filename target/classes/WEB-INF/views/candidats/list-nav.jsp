<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>${title}</title>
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
                <h1>${title}</h1>
                <p>Gestion des candidats</p>
            </div>
            <div class="card-body">
                <div class="actions-bar">
                    <a href="${pageContext.request.contextPath}/candidats/add" class="btn-submit" style="display: inline-block; text-decoration: none; margin-bottom: 30px;">
                        ➕ Ajouter un Candidat
                    </a>
                    <a href="${pageContext.request.contextPath}/" class="btn-submit" style="display: inline-block; text-decoration: none; margin-bottom: 30px; background: linear-gradient(135deg, var(--cyan-neon), var(--violet-neon));">
                        🏠 Menu Principal
                    </a>
                </div>

                <div class="table-container">
                    <table class="data-table">
                        <thead>
                            <tr>
                                <th>ID</th>
                                <th>Nom</th>
                                <th>Actions</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach var="candidat" items="${candidats}">
                                <tr>
                                    <td>${candidat.id}</td>
                                    <td><strong>${candidat.nom}</strong></td>
                                    <td class="actions">
                                        <a href="${pageContext.request.contextPath}/candidats/edit/${candidat.id}" class="btn-edit">✏️ Modifier</a>
                                        <a href="${pageContext.request.contextPath}/candidats/delete/${candidat.id}" 
                                           class="btn-delete" 
                                           onclick="return confirm('Êtes-vous sûr de vouloir supprimer ${candidat.nom} ?')">🗑️ Supprimer</a>
                                    </td>
                                </tr>
                            </c:forEach>
                        </tbody>
                    </table>
                </div>

                <c:if test="${empty candidats}">
                    <div class="alert alert-info">
                        <h4>📭 Aucun candidat</h4>
                        <p>Aucun candidat n'a été trouvé. Commencez par en ajouter un !</p>
                    </div>
                </c:if>

                <div class="alert alert-info">
                    <h4>👨‍🎓 Gestion des candidats</h4>
                    <ul>
                        <li><strong>CREATE</strong> : Ajouter de nouveaux élèves</li>
                        <li><strong>READ</strong> : Consulter la liste des élèves</li>
                        <li><strong>UPDATE</strong> : Modifier les informations des élèves</li>
                        <li><strong>DELETE</strong> : Supprimer les élèves</li>
                    </ul>
                </div>
            </div>
        </div>
    </div>

    <style>
        .actions-bar {
            display: flex;
            gap: 20px;
            margin-bottom: 30px;
            flex-wrap: wrap;
        }

        .table-container {
            overflow-x: auto;
            margin: 20px 0;
        }

        .data-table {
            width: 100%;
            border-collapse: collapse;
            background: linear-gradient(145deg, rgba(26, 26, 46, 0.8), rgba(76, 29, 149, 0.2));
            border-radius: 15px;
            overflow: hidden;
            box-shadow: 0 0 30px rgba(139, 92, 246, 0.3);
        }

        .data-table th,
        .data-table td {
            padding: 15px;
            text-align: left;
            border-bottom: 1px solid rgba(139, 92, 246, 0.2);
        }

        .data-table th {
            background: linear-gradient(135deg, var(--violet-cosmique), var(--violet-neon));
            color: var(--blanc-neon);
            font-weight: 600;
            text-transform: uppercase;
            letter-spacing: 1px;
        }

        .data-table tr:hover {
            background: rgba(139, 92, 246, 0.1);
            transition: all 0.3s ease;
        }

        .actions {
            display: flex;
            gap: 10px;
        }

        .btn-edit {
            padding: 8px 15px;
            background: linear-gradient(135deg, var(--cyan-neon), var(--violet-neon));
            color: var(--blanc-neon);
            text-decoration: none;
            border-radius: 8px;
            font-size: 0.9rem;
            transition: all 0.3s ease;
        }

        .btn-edit:hover {
            transform: translateY(-2px);
            box-shadow: 0 5px 15px rgba(0, 212, 255, 0.4);
        }

        .btn-delete {
            padding: 8px 15px;
            background: linear-gradient(135deg, var(--rose-neon), var(--violet-neon));
            color: var(--blanc-neon);
            text-decoration: none;
            border-radius: 8px;
            font-size: 0.9rem;
            transition: all 0.3s ease;
        }

        .btn-delete:hover {
            transform: translateY(-2px);
            box-shadow: 0 5px 15px rgba(255, 0, 110, 0.4);
        }

        @media (max-width: 768px) {
            .actions-bar {
                flex-direction: column;
            }
            
            .data-table {
                font-size: 0.9rem;
            }
            
            .data-table th,
            .data-table td {
                padding: 10px;
            }
            
            .actions {
                flex-direction: column;
            }
        }
    </style>
</body>
</html>
